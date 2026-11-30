# iAgent Android 版

iAgent 是 [ai.iagent.dev](https://ai.iagent.dev/) 的 Android 用戶端。開啟 App 後可先瀏覽工作台、模型和公開技能。使用 iAgent 帳號登入後可以聊天、生成圖片或影片。

[English](README.md) · [简体中文](README_ZH_CN.md) · [下載 APK](https://github.com/nbb2025/rikkahub/releases)

## 安裝

下載簽名通用 APK，支援執行 Android 8.0 或更新版本的 ARM64 手機和 x86_64 模擬器。 [GitHub 版本下載](https://github.com/nbb2025/rikkahub/releases)

## 工作台

- **聊天**依帳號同步可用的 iAgent 分組和模型，支援助理、對話紀錄、附件、工具呼叫、Skill 和 MCP。
- **創作**提供 GPT Image 等圖片模型，以及 Wan、Video-LT 等影片模型。圖片和影片各自保留草稿，參考素材和參數依模型調整。
- **模型廣場**可查看線上模型的分組價和基準價。登入後可查看各分組和模型近 24 小時的請求監控。模型選擇器優先使用 iAgent 的線上排序，缺少規則時依名稱自然降冪排列。
- **餘額儲值**在官網完成，也可在網站查看訂單。返回 App 後會重新整理餘額。 [官網儲值](https://ai.iagent.dev/app/billing#recharge)
- **Agent 技能**支援在 [Skills.sh](https://skills.sh/) 尋找公開技能，也能從 GitHub、ZIP 或 `SKILL.md` 檔案匯入。

「帳號 → 應用程式偏好設定 → 關於」提供官網及開放原始碼儲存庫。iAgent QQ 群組號碼為 **116098473**，點選號碼即可複製。

## 開發與組建

每次推送至 `master`，GitHub Actions 會執行測試並上傳精簡後的通用 APK。 [Android 開發與組建文件](docs/android.md)

## 開放原始碼授權

iAgent 改編自 [RikkaHub](https://github.com/rikkahub/rikkahub)。原始碼採用 [GNU AGPL-3.0](LICENSE) 授權，各模組及依賴套件另有各自的聲明。
