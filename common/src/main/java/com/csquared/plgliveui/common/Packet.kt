package com.csquared.plgliveui.common

import kotlinx.serialization.Serializable

@Serializable
data class Packet(
    val roundArea: RoundAreaPacket? = null,
    val doraArea: DoraAreaPacket? = null,
    val playersArea: PlayersAreaPacket? = null
)

@Serializable
data class RoundAreaPacket(
    val round: Round? = null,
    val riichiCount: Int? = null,
    val honbaCount: Int? = null
)

@Serializable
sealed class DoraAreaPacket {
    data class Add(val tile: Tile) : DoraAreaPacket()
    data class Remove(val tile: Tile) : DoraAreaPacket()
    data object Clear : DoraAreaPacket()
}

@Serializable
data class PlayersAreaPacket(
    val playerStat1: PlayerStatPacket? = null,
    val playerStat2: PlayerStatPacket? = null,
    val playerStat3: PlayerStatPacket? = null,
    val playerStat4: PlayerStatPacket? = null
)

@Serializable
data class PlayerStatPacket(
    val player: Player? = null,
    val dealer: Boolean? = null,
    val score: Int? = null,
    val riichi: Boolean? = null,
    val op: PlayerStatOp? = null
)

@Serializable
sealed class PlayerStatOp {
    data class StartScoreDiff(val handScoreDiff: Int, val tableScoreDiff: Int) : PlayerStatOp()
    data class StartSummary(val yakuList: List<Yaku>, val han: Han) : PlayerStatOp()
}