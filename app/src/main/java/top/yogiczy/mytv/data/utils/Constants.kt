package top.yogiczy.mytv.data.utils

/**
 * 常量
 */
object Constants {
    /**
     * 应用 标题
     */
    const val APP_TITLE = "酒店直播"

    /**
     * 应用 代码仓库
     */
    const val APP_REPO = "https://github.com/ddon900/MyTV"

    /**
     * IPTV源地址（默认：zb.php 直播源）
     */
    const val IPTV_SOURCE_URL = "http://47.120.41.246:8025/vip/jar/zb.php"

    /**
     * IPTV备用源地址（酒店源，在设置页「自定义直播源」中手动切换）
     */
    const val IPTV_SOURCE_URL_BACKUP = "https://gitee.com/ddon900/al/raw/master/jd.txt"

    /**
     * IPTV源缓存时间（毫秒）
     */
    const val IPTV_SOURCE_CACHE_TIME = 1000 * 60 * 60 * 24L // 24小时

    /**
     * 节目单XML地址（112114 数据的 Gitee 国内镜像，每 2 小时同步）
     */
    // 112114 官方源含 CCTV1，但 Gitee 同步的 112114.xml.gz 缺 CCTV1（直播源首个频道），
    // 导致默认频道一直显示"暂无节目单"。erw 源 display-name 规范含 CCTV1 且国内 Gitee 直连。
    const val EPG_XML_URL = "https://gitee.com/taksssss/tv/raw/main/epg/erw.xml.gz"

    /**
     * 节目单刷新时间阈值（小时）
     */
    const val EPG_REFRESH_TIME_THRESHOLD = 2 // 不到2点不刷新

    /**
     * Git最新版本信息（Gitee 发行版，国内直连可用）
     * 发布新版本时在 gitee.com/ddon900/hdtv 创建 Release：
     * tag 用 v 开头（如 v2.6.9），APK 作为附件上传。
     */
    const val GIT_RELEASE_LATEST_URL =
        "https://gitee.com/api/v5/repos/ddon900/hdtv/releases/latest"

    /**
     * GitHub加速代理地址（Gitee 更新源不使用此代理，仅保留兼容）
     */
    const val GITHUB_PROXY = "https://mirror.ghproxy.com/"

    /**
     * HTTP请求重试次数
     */
    const val HTTP_RETRY_COUNT = 10L

    /**
     * HTTP请求重试间隔时间（毫秒）
     */
    const val HTTP_RETRY_INTERVAL = 3000L

    /**
     * 播放器 userAgent
     */
    const val VIDEO_PLAYER_USER_AGENT = "ExoPlayer"

    /**
     * 日志历史最大保留条数
     */
    const val LOG_HISTORY_MAX_SIZE = 50

    /**
     * 播放器加载超时
     */
    const val VIDEO_PLAYER_LOAD_TIMEOUT = 1000L * 15 // 15秒

    /**
     * 界面 超时未操作自动关闭界面
     */
    const val UI_SCREEN_AUTO_CLOSE_DELAY = 1000L * 15 // 15秒

    /**
     * 界面 时间显示前后范围
     */
    const val UI_TIME_SHOW_RANGE = 1000L * 30 // 前后30秒

    /**
     * 界面 临时面板界面显示时间
     */
    const val UI_TEMP_PANEL_SCREEN_SHOW_DURATION = 1500L // 1.5秒
}