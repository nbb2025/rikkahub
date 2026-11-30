# iAgent for Android

iAgent brings [ai.iagent.dev](https://ai.iagent.dev/) to Android. Open the workbench as a guest, browse models and public skills, and sign in with your iAgent account when you want to chat or create media.

[简体中文](README_ZH_CN.md) · [繁體中文](README_ZH_TW.md) · [Download APK](https://github.com/nbb2025/rikkahub/releases)

## Install

Install the signed universal APK on ARM64 phones or x86_64 Android emulators running Android 8.0 or later. [GitHub Releases](https://github.com/nbb2025/rikkahub/releases)

## Workbench

- **Chat** uses the models and groups available to your iAgent account. Create assistants, manage conversations, attach files, and enable Skills or MCP tools per assistant.
- **Studio** supports GPT Image and other image models, and video models such as Wan and Video-LT. Image and video drafts are independent. Each model shows the reference inputs and parameters it accepts.
- **Model catalog** shows group-adjusted and base prices for live iAgent models. Sign in to see 24-hour request monitoring by group and model. Model pickers follow the iAgent catalog order with a natural descending fallback.
- **Balance** opens the website to recharge and view orders. Your balance refreshes when you return to the app. [iAgent recharge](https://ai.iagent.dev/app/billing#recharge)
- **Agent Skills** can browse [Skills.sh](https://skills.sh/) and import from GitHub, a ZIP package, or a `SKILL.md` file.

Visit **Account → Preferences → About** for the official site, source and QQ community. The QQ group number is **116098473**.

## Development

GitHub Actions tests each push to `master` and uploads an optimized universal APK. [Android development and builds](docs/android.md)

## License

iAgent is based on [RikkaHub](https://github.com/rikkahub/rikkahub). The source is available under [GNU AGPL-3.0](LICENSE). See individual modules and dependencies for their notices.
