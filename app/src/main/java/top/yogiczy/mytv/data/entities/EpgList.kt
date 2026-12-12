package top.yogiczy.mytv.data.entities

import androidx.compose.runtime.Immutable
import top.yogiczy.mytv.data.entities.Epg.Companion.currentProgrammes
import top.yogiczy.mytv.data.utils.ChannelNameUtils

@Immutable
data class EpgList(
    val value: List<Epg> = emptyList(),
) : List<Epg> by value {
    companion object {
        /**
         * 按频道名查找节目单：先精确匹配，再按归一化名称匹配。
         * 用于消除 CCTV1 / CCTV-1 / CCTV-1综合 / CCTV5plus 等写法差异。
         */
        fun EpgList.find(channelName: String): Epg? =
            firstOrNull { it.channel == channelName }
                ?: firstOrNull {
                    ChannelNameUtils.normalize(it.channel) == ChannelNameUtils.normalize(channelName)
                }

        /**
         * 当前节目/下一个节目
         */
        fun EpgList.currentProgrammes(iptv: Iptv): EpgProgrammeCurrent? {
            return find(iptv.channelName)?.currentProgrammes()
        }
    }
}