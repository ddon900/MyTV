package top.yogiczy.mytv

import android.app.Application
import top.yogiczy.mytv.data.utils.Constants
import top.yogiczy.mytv.ui.utils.SP

private const val KEY_BACKUP_SOURCE_PRESET = "backup_source_preset"

class MyTVApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        UnsafeTrustManager.enableUnsafeTrustManager()
        AppGlobal.cacheDir = applicationContext.cacheDir
        SP.init(applicationContext)

        // 首次启动预置备用源，之后可在设置页「自定义直播源」中手动切换
        val sp = SP.getInstance(applicationContext)
        if (!sp.getBoolean(KEY_BACKUP_SOURCE_PRESET, false)) {
            SP.iptvSourceUrlHistoryList += setOf(Constants.IPTV_SOURCE_URL_BACKUP)
            sp.edit().putBoolean(KEY_BACKUP_SOURCE_PRESET, true).apply()
        }
    }
}
