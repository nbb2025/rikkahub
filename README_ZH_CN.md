# iAgent 安卓版

iAgent 是 [ai.iagent.dev](https://ai.iagent.dev/) 的安卓客户端。打开 App 可以先浏览工作台、模型和公开技能。使用 iAgent 账号登录后可以聊天、生成图片或视频。

[English](README.md) · [繁體中文](README_ZH_TW.md) · [下载 APK](https://github.com/nbb2025/rikkahub/releases)

## 安装

下载签名通用 APK，支持运行 Android 8.0 或更新版本的 ARM64 手机和 x86_64 模拟器。 [GitHub 版本下载](https://github.com/nbb2025/rikkahub/releases)

## 工作台

- **聊天**会按账号同步可用的 iAgent 分组和模型。支持助手、会话历史、文件附件、工具调用、Skill 和 MCP。
- **创作**提供 GPT Image 等图片模型，以及 Wan、Video-LT 等视频模型。图片和视频分别保留草稿，参考素材和参数随模型变化。
- **模型广场**可查看线上模型的分组价和基础价。登录后可查看各分组和模型近 24 小时的请求监控。模型选择器优先使用 iAgent 线上排序规则，缺少规则时按名称自然降序排列。
- **余额充值**在官网完成，也可以在网站查看订单。返回 App 后会刷新余额。 [官网充值](https://ai.iagent.dev/app/billing#recharge)
- **Agent 技能**支持发现 [Skills.sh](https://skills.sh/) 上的公开技能，也可从 GitHub、ZIP 或 `SKILL.md` 文件导入。

在「账号 → 应用偏好 → 关于」可以找到官网和开源仓库。iAgent QQ 群号为 **116098473**，点群号即可复制。

## 开发与构建

每次推送到 `master`，GitHub Actions 会执行测试并上传精简后的通用 APK。 [Android 开发和构建文档](docs/android.md)

## 开源许可

iAgent 基于 [RikkaHub](https://github.com/rikkahub/rikkahub) 开发，源码遵循 [GNU AGPL-3.0](LICENSE)。各模块和依赖的版权信息见其声明。
