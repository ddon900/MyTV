<div align="center">
    <h1>酒店直播</h1>
    <p>为国内小型酒店与民宿打造的专用电视直播 APK</p>
    <p>开箱即用 · 国内直连 · 遥控器友好 · 节目单准确 · 支持自动更新</p>
</div>

<div align="center">

![GitHub repo size](https://img.shields.io/github/repo-size/ddon900/MyTV)
![GitHub Repo stars](https://img.shields.io/github/stars/ddon900/MyTV)
![GitHub all releases](https://img.shields.io/github/downloads/ddon900/MyTV/total)

</div>

---

## 简介

**酒店直播**是一款面向国内**小型酒店、民宿、公寓、客栈**场景定制的 Android TV 直播应用。

它解决的很直接：客房里的电视接上网线/WiFi 就能看央视、卫视直播，装修好、通电就能用，不用住客或前台去折腾订阅源和节目单。默认源、节目单、更新通道全部指向**国内可直接访问的服务器**，不依赖境外网络，也不需要 IPv6。

应用基于原生 Android 开发，界面按电视遥控器的使用习惯设计，支持数字键选台、频道收藏、当天节目单、开机自启等酒店客房常用功能。

## 为什么适合酒店 / 民宿

- **开箱即用**：首次安装即配好直播源与节目单，通电联网就能看，无需前期配置。
- **国内直连**：直播源、节目单、版本更新均使用国内服务器，不翻墙、不依赖 IPv6。
- **节目单准确**：针对央视频道做了名称归一化（`CCTV1综合`、`CCTV13新闻` 等都能正确匹配），默认频道即可显示当天节目。
- **遥控器优先**：方向键 / 数字键选台、菜单键呼出设置，大字体大按钮，老人小孩都会用。
- **弱网也能看**：直播源缓存 24 小时，遇到源站临时不可用会自动回退到缓存，减少客房投诉。
- **集中维护、自动更新**：新版本发布后客户端自动提示升级，不用逐台电视手动装包。

## 功能特性

- [x] 数字键 / 方向键换台，频道列表上下滑动
- [x] 当天节目单（菜单键或双击屏幕打开）
- [x] 频道收藏与收藏列表
- [x] 多线路自动切换（某条线路失败自动尝试下一条）
- [x] 多订阅源、多节目单手动切换
- [x] 自定义订阅源 / 自定义节目单
- [x] 开机自启
- [x] 自动更新（Gitee 国内通道）
- [x] 网页端集中设置（同一局域网内浏览器访问）
- [x] 画面比例、缓存时间等常用选项

## 操作方式

> 遥控器操作与主流电视播放软件类似。

| 操作 | 遥控器 | 触屏 |
| --- | --- | --- |
| 切换频道 | 上下方向键 / 数字键 | 屏幕上下滑动 |
| 确认 / 选中 | OK 键 | 单击屏幕 |
| 打开设置 / 节目单 | 菜单键、帮助键 | 双击屏幕 |
| 收藏频道 | 长按 OK 键 | 长按屏幕 |
| 切换线路 | 左右方向键 | 屏幕左右滑动 |

**触摸键位对应**：上下左右滑动 = 方向键；点击 = OK 键；长按 = 长按 OK 键；双击 = 菜单键。

## 默认配置

| 项目 | 地址 / 说明 |
| --- | --- |
| 默认直播源 | `http://47.120.41.246:8025/vip/jar/zb.php` |
| 备用直播源 | `https://gitee.com/ddon900/al/raw/master/jd.txt`（酒店源，设置页手动切换） |
| 节目单（EPG） | `https://gitee.com/taksssss/tv/raw/main/epg/erw.xml.gz`（国内 Gitee 镜像，约 2 小时同步） |
| 版本更新 | `https://gitee.com/api/v5/repos/ddon900/hdtv/releases/latest` |

> 备用源只在设置里**手动切换**，不会自动轮询。切换入口：设置 → 自定义订阅源 → 从历史列表中选择。
> 当默认源临时不可用时，应用会使用本地缓存（缓存有效期 24 小时）继续播放。

## 网页端设置

在同一局域网内，用浏览器访问：

```
http://<电视设备IP>:10481
```

可集中配置自定义订阅源、自定义节目单、缓存时间等。支持 m3u、tvbox 格式的订阅源，以及 `.xml` / `.xml.gz` 格式的节目单。

> 说明：设置网页引用了 `jsdelivr` 的 CDN，请保证设备能正常访问；否则部分页面样式可能加载不出来（不影响核心设置功能）。

## 安装与部署

1. 将 `酒店直播-2.6.8.apk` 拷贝到 U 盘，插到电视 / 盒子上用文件管理器安装；或通过 adb 推送安装。
2. 首次启动会加载默认直播源与节目单，稍等片刻即可看到画面。
3. 在设置中按需开启**开机自启**（客房电视建议开启）。
4. 同一批设备可在网页端统一配置，减少逐台操作。

**系统要求**：Android 5.0 及以上，Android TV / 电视盒子优先。

## 自动更新

客户端会从 Gitee 检查最新版本。**发布新版本的正确流程**：

1. 在 `gitee.com/ddon900/hdtv` 创建一个 Release；
2. tag 必须以 `v` 开头，例如 `v2.6.9`；
3. 把 APK 作为附件上传（作为第一个附件）；
4. 客户端检测到新版本后会提示升级。

> ⚠️ **签名一致性**：所有后续版本必须使用同一把正式签名（`hdtv-release.jks`）打包，否则客户端无法覆盖安装，会被当成不同应用。签名文件与 `key.properties` 不入库，请妥善保管。

> 说明：源码推送到 GitHub 只是源码备份，与客户端自动更新无关；自动更新走的是上面的 Gitee Release 通道。

## 下载

在右侧 Releases 下载已签名的正式 APK，或拉取源码本地编译。当前正式版本：**2.6.8**（versionCode 268，包名 `com.Alang.HDtv`）。

## 技术说明（维护者）

- 基于 Android 原生开发，Jetpack Compose TV / Leanback，ExoPlayer 播放。
- 频道名归一化模块统一 `CCTV1` / `CCTV-1` / `CCTV1综合` 等写法，保证节目单匹配；保留 `CCTV4K`、`CCTV8K` 独立频道不误合并。
- 发布构建启用 R8 与资源压缩，正式包约 4.5 MB。
- 本地编译需在 `local.properties` 配置 Android SDK；正式签名所需 `key.properties` 与 `*.jks` 放在项目根目录（已加入 `.gitignore`）。

## 赞赏

维护不易，持续更新。扫码赞赏：

<img src="./screenshots/mm_reward_qrcode.png" width="48%"/>

## 致谢

本项目基于 [yaoxieyoulei/my_tv](https://github.com/yaoxieyoulei/my_tv) 二次定制，在此致谢原作者及以下项目：

- [my-tv](https://github.com/lizongying/my-tv)
- [参考设计稿](https://github.com/lizongying/my-tv/issues/594)
- [IPV6直播源](https://github.com/zhumeng11/IPTV)
- [live](https://github.com/fanmingming/live)
