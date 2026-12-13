# cloud-mail 安卓客户端

基于 [maillab/cloud-mail](https://github.com/maillab/cloud-mail)（基于 Cloudflare 的一站式邮箱服务平台）的安卓客户端。

cloud-mail 前端为 Vue3 + Element Plus 响应式页面，本项目采用「原生壳 + WebView」方案加载你**自己部署的 cloud-mail 服务**，并补齐移动端原生能力。推送到 GitHub 后，Actions 会自动构建出可直接安装的 APK，无需本地安装 Android 开发环境。

## 功能

- 首次启动填写自己的 cloud-mail 服务地址（支持 https / http），地址持久保存
- 完整加载 cloud-mail 网页端：登录注册、收发邮件、群发、附件、验证码识别、管理后台等（与网页端能力一致）
- 附件上传：原生文件选择器，支持多选
- 附件下载：交给系统 DownloadManager，带登录 Cookie，保存到系统「下载」目录并显示通知
- 下拉刷新、返回键网页回退
- 站内链接应用内打开，站外链接及 mailto / tel 交给系统处理
- 断网 / 服务不可达时显示错误页，可重试或更换服务地址
- 跟随系统深色模式（网页端配色由 cloud-mail 自身控制）

## 通过 GitHub 自动构建 APK（推荐）

1. 在 GitHub 新建一个仓库（如 `cloud-mail-android`）。
2. 把本目录下的**全部文件**上传到仓库根目录（注意保留 `.github/workflows/build.yml` 的目录结构；网页端拖拽上传时请直接拖入文件夹内的所有内容，或使用 `git push`）。
3. 上传完成后进入仓库的 **Actions** 页签，工作流「构建 APK」会自动运行（也可手动点 *Run workflow* 触发）。
4. 构建成功后（约 3~5 分钟），在该次运行页面底部的 **Artifacts** 下载 `cloud-mail-android-apk`，解压得到 `cloud-mail-android.apk`，传到手机安装即可。
5. 如需发布正式版本：打一个 `v` 开头的 tag（如 `v1.0.0`）并推送，Actions 会自动把 APK 附到 GitHub Release：

   ```bash
   git tag v1.0.0
   git push origin v1.0.0
   ```

> APK 使用 debug 签名，可直接安装使用；如需上架应用商店，请在 `app/build.gradle.kts` 中替换为你自己的正式签名。

## 使用方法

1. 先按 [cloud-mail 部署文档](https://docs.skymail.ink) 部署好自己的邮箱服务（需要一个域名 + Cloudflare 账号）。
2. 安装并打开本客户端，填写你的服务地址（如 `https://mail.example.com`），点击「进入邮箱」。
3. 之后正常使用网页端的全部功能。需要更换服务地址时：在断网错误页点「更换服务地址」，或清除应用数据后重新打开。

## 本地构建（可选）

环境要求：JDK 17、Android SDK（compileSdk 34）、Gradle 8.7+。

```bash
gradle assembleRelease
# 产物：app/build/outputs/apk/release/app-release.apk
```

也可以直接用 Android Studio 打开本目录。

## 项目结构

```
cloud-mail-android/
├── .github/workflows/build.yml   # GitHub Actions 自动构建 APK
├── app/
│   ├── build.gradle.kts          # 模块构建配置（release 用 debug 签名，可直接安装）
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/cloudmail/client/
│       │   ├── MainActivity.kt   # WebView 主界面：上传/下载/刷新/回退/错误页
│       │   ├── SetupActivity.kt  # 服务地址配置页
│       │   └── Prefs.kt          # 地址持久化
│       └── res/                  # 布局、图标、主题、文案
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 技术说明与边界

- 最低支持 Android 8.0（API 26），目标 API 34
- 本客户端是 cloud-mail 的移动端壳，**不包含邮件服务端**，必须先有可访问的 cloud-mail 部署实例
- 新邮件的系统级推送依赖服务端能力，cloud-mail 目前提供 TG 机器人 / 邮箱转发推送，本客户端不做后台常驻轮询
- 上游项目采用 MIT 许可证，本项目同样以 MIT 发布

## 许可证

[MIT](LICENSE)
