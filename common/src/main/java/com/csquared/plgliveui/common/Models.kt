package com.csquared.plgliveui.common

import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val id: Long,
    val name: String,
    val title: String,
    val color: Long,
    val photoPath: String
)

@Serializable
enum class Round(val displayName: String) {
    EAST1("东1局"),
    EAST2("东2局"),
    EAST3("东3局"),
    EAST4("东4局"),
    SOUTH1("南1局"),
    SOUTH2("南2局"),
    SOUTH3("南3局"),
    SOUTH4("南4局"),
    WEST1("西1局"),
    WEST2("西2局"),
    WEST3("西3局"),
    WEST4("西4局")
}

@Serializable
enum class Tile(val label: String) {
    S0("0s"), S1("1s"), S2("2s"), S3("3s"), S4("4s"),
    S5("5s"), S6("6s"), S7("7s"), S8("8s"), S9("9s"),
    M0("0m"), M1("1m"), M2("2m"), M3("3m"), M4("4m"),
    M5("5m"), M6("6m"), M7("7m"), M8("8m"), M9("9m"),
    P0("0p"), P1("1p"), P2("2p"), P3("3p"), P4("4p"),
    P5("5p"), P6("6p"), P7("7p"), P8("8p"), P9("9p"),
    Z1("1z"), Z2("2z"), Z3("3z"), Z4("4z"), Z5("5z"),
    Z6("6z"), Z7("7z")
}

@Serializable
sealed class Yaku(val label: String, val han: Han, val isShokuYaku: Boolean) {
    data object Riichi : Yaku("立直", Han.Normal(1), false)
    data object WRiichi : Yaku("两立直", Han.Normal(2), false)
    data object Tanyao : Yaku("断幺", Han.Normal(1), false)
    data object Pinfu : Yaku("平和", Han.Normal(1), false)
    data object Tsumo : Yaku("自摸", Han.Normal(1), false)
    data object Ippatsu : Yaku("一发", Han.Normal(1), false)
    data object Ipeiko : Yaku("一盃口", Han.Normal(1), false)
    data object Ton : Yaku("役牌: 东", Han.Normal(1), false)
    data object Nan : Yaku("役牌: 南", Han.Normal(1), false)
    data object Sha : Yaku("役牌: 西", Han.Normal(1), false)
    data object Pei : Yaku("役牌: 北", Han.Normal(1), false)
    data object Haku : Yaku("役牌: 白", Han.Normal(1), false)
    data object Hatsu : Yaku("役牌: 发", Han.Normal(1), false)
    data object Chun : Yaku("役牌: 中", Han.Normal(1), false)
    data object Haitei : Yaku("海底", Han.Normal(1), false)
    data object Houtei : Yaku("河底", Han.Normal(1), false)
    data object Rinshan : Yaku("岭上", Han.Normal(1), false)
    data object Chankan : Yaku("抢杠", Han.Normal(1), false)
    data object Sanshoku : Yaku("三色同顺", Han.Normal(2), true)
    data object SanshokuDoukou : Yaku("三色同刻", Han.Normal(2), false)
    data object Toitoi : Yaku("对对和", Han.Normal(2), false)
    data object Chiitoi : Yaku("七对", Han.Normal(2), false)
    data object Ittsu : Yaku("一气通贯", Han.Normal(2), true)
    data object Chanta : Yaku("混全带幺九", Han.Normal(2), true)
    data object Sananko : Yaku("三暗刻", Han.Normal(2), false)
    data object Sankantsu : Yaku("三杠子", Han.Normal(2), false)
    data object Honitsu : Yaku("混一色", Han.Normal(3), true)
    data object Junchan : Yaku("纯全带幺九", Han.Normal(3), true)
    data object Ryanpeiko : Yaku("二盃口", Han.Normal(3), false)
    data object Honroto : Yaku("混老头", Han.Normal(2), false)
    data object Suanko : Yaku("四暗刻", Han.Yakuman(1), false)
    data object SuankoTanki : Yaku("四暗刻单骑", Han.Yakuman(2), false)
    data object Daisangen : Yaku("大三元", Han.Yakuman(1), false)
    data object Shosangen : Yaku("小三元", Han.Normal(2), false)
    data object Kokushi : Yaku("国士无双", Han.Yakuman(1), false)
    data object Kokushi13 : Yaku("国士无双十三面", Han.Yakuman(2), false)
    data object Shosuushi : Yaku("小四喜", Han.Yakuman(1), false)
    data object Daisuushi : Yaku("大四喜", Han.Yakuman(2), false)
    data object Tsuiso : Yaku("字一色", Han.Yakuman(1), false)
    data object Ryuiso : Yaku("绿一色", Han.Yakuman(1), false)
    data object Churen : Yaku("九莲宝灯", Han.Yakuman(1), false)
    data object Churen9 : Yaku("纯正九莲宝灯", Han.Yakuman(2), false)
    data object Chinroto : Yaku("清老头", Han.Yakuman(1), false)
    data object Tenhou : Yaku("天和", Han.Yakuman(1), false)
    data object Chiihou : Yaku("地和", Han.Yakuman(1), false)
    data object Sukantsu : Yaku("四杠子", Han.Yakuman(1), false)
    data class Dora(val count: Int) : Yaku("宝牌 $count", Han.Normal(count), false)
    data class AkaDora(val count: Int) : Yaku("红宝牌 $count", Han.Normal(count), false)
    data class UraDora(val count: Int) : Yaku("里宝牌 $count", Han.Normal(count), false)
}

@Serializable
sealed class Han(val label: String, val index: Int) {
    data class Normal(val han: Int, val fu: Int? = 0) : Han("${han}番${fu}符", han)
    data object Mangan : Han("满贯", 5)
    data object Haneman : Han("跳满", 6)
    data object Baiman : Han("倍满", 8)
    data object Sanbaiman : Han("三倍满", 11)
    data class Yakuman(val multiple: Int) : Han("役满", 13)
    data object FalseWin : Han("诈和", 0)
}

object MockedModel {
    val HaganePlayer = Player(
        id = 1,
        name = "吕 修钢",
        title = "相公协会会长",
        color = 0xFF7831AE,
        photoPath = "D:\\AndroidStudioProjects\\plg-liveui\\photo-hagane2.png"
    )
    val ZhishengPlayer = Player(
        id = 1,
        name = "谭 智升",
        title = "秘技 · 副露见红",
        color = 0xFF576959,
        photoPath = "D:\\AndroidStudioProjects\\plg-liveui\\photo-zhisheng.png"
    )
}