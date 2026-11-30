package me.rerere.rikkahub.data.iagent

import me.rerere.ai.provider.Model
import me.rerere.ai.provider.ProviderSetting
import me.rerere.rikkahub.data.datastore.DEEPSEEK_PROVIDER
import me.rerere.rikkahub.data.datastore.DEEPSEEK_PROVIDER_ID
import me.rerere.rikkahub.data.datastore.Settings
import me.rerere.rikkahub.data.datastore.normalizedForIagent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.uuid.Uuid

class IagentLaunchPolicyTest {
    @Test
    fun keepsIagentAndDeepSeekAndRemovesReviewModelsFromStoredSettings() {
        val review = Model(modelId = "codex-auto-review", displayName = "Codex Auto Review")
        val chat = Model(modelId = "gpt-6.1-sol", providerOverwrite = ProviderSetting.OpenAI(name = "Other"))
        val deepSeekModel = Model(modelId = "deepseek-chat", providerOverwrite = ProviderSetting.OpenAI(name = "Other"))
        val deepSeek = DEEPSEEK_PROVIDER.copy(apiKey = "fixture-deepseek-key", models = listOf(deepSeekModel, review))
        val managed = ProviderSetting.OpenAI(
            name = "iAgent",
            baseUrl = "$IAGENT_ORIGIN/v1",
            apiKey = IagentKeyRef(1, 2, false).encode(),
            enabled = false,
            models = listOf(review, chat),
        )
        val settings = Settings(
            providers = listOf(
                managed,
                deepSeek,
                ProviderSetting.OpenAI(name = "Other", models = listOf(Model(modelId = "other"))),
                managed.copy(id = Uuid.random(), baseUrl = "https://other.example/v1"),
            ),
            chatModelId = review.id,
            favoriteModels = listOf(review.id),
        ).normalizedForIagent()
        assertEquals(listOf(managed.id, DEEPSEEK_PROVIDER_ID), settings.providers.map { it.id })
        val (storedIagent, storedDeepSeek) = settings.providers
        assertTrue(storedIagent.enabled)
        assertEquals(listOf(chat.id), storedIagent.models.map { it.id })
        assertNull(storedIagent.models.single().providerOverwrite)
        assertEquals(deepSeek.apiKey, (storedDeepSeek as ProviderSetting.OpenAI).apiKey)
        assertEquals(listOf(deepSeekModel.copy(providerOverwrite = null)), storedDeepSeek.models)
        assertEquals(chat.id, settings.chatModelId)
        assertTrue(settings.favoriteModels.isEmpty())
        assertTrue(isIagentReviewModel("alias", "Codex Auto Review"))
        assertTrue(!isIagentReviewModel("gemini-3-pro-image-preview", "Gemini Image Preview"))
    }

    @Test
    fun restoresBuiltInDeepSeekWithoutReusingCredentialsForAnAlternateEndpoint() {
        val custom = DEEPSEEK_PROVIDER.copy(baseUrl = "https://other.example", apiKey = "fixture-other-key")
        val settings = Settings(providers = listOf(custom)).normalizedForIagent()
        val provider = settings.providers.single() as ProviderSetting.OpenAI
        assertEquals(DEEPSEEK_PROVIDER_ID, provider.id)
        assertEquals(DEEPSEEK_PROVIDER.baseUrl, provider.baseUrl)
        assertEquals("", provider.apiKey)
        assertTrue(provider.builtIn)
        assertEquals(settings, settings.normalizedForIagent())
    }

    @Test
    fun followsCatalogOrderAndUsesNaturalDescendingFallback() {
        val models = listOf("free-2", "claude-haiku-9", "gpt-5-terra", "free-11", "gpt-6-sol", "claude-opus-4")
            .map { IagentCatalogModel(id = it, name = it) }
        val catalog = IagentCatalog(
            models,
            groupOrder = listOf(3L, 4L),
            sortRules = listOf(
                IagentModelSortRule("gpt-*", "version-tier", listOf("Terra", "Sol")),
                IagentModelSortRule("claude-*", "tier-version", listOf("Opus", "Haiku")),
            ),
        )
        assertEquals(
            listOf("gpt-6-sol", "gpt-5-terra", "claude-opus-4", "claude-haiku-9", "free-11", "free-2"),
            catalog.orderModels(models).map { it.id }
        )
        val groups = listOf(1L to "Group 2", 4L to "A", 3L to "B", 5L to "Group 11")
        assertEquals(listOf(3L, 4L, 5L, 1L), catalog.orderGroups(groups, { it.first }, { it.second }).map { it.first })
    }
}
