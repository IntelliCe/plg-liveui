@file:JvmName("PLGLiveUI")

package com.csquared.plgliveui

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.csquared.plgliveui.common.DoraAreaPacket
import com.csquared.plgliveui.common.MockedModel
import com.csquared.plgliveui.common.PlayerStatOp
import com.csquared.plgliveui.common.Tile
import com.csquared.plgliveui.theme.LiveUITheme
import com.csquared.plgliveui.ui.LiveUI
import com.csquared.plgliveui.ui.dora.rememberDoraAreaState
import com.csquared.plgliveui.ui.player.rememberPlayerStatState
import com.csquared.plgliveui.ui.player.rememberPlayersAreaState
import com.csquared.plgliveui.ui.round.rememberRoundAreaState
import org.koin.core.context.startKoin
import java.awt.Dimension
import java.net.Inet4Address
import java.net.NetworkInterface

fun main() = application {
    startKoin {
        modules(appModule)
    }

    val roundAreaState = rememberRoundAreaState()
    val doraAreaState = rememberDoraAreaState(listOf(Tile.M8))
    val playersAreaState = rememberPlayersAreaState(
        rememberPlayerStatState(MockedModel.HaganePlayer, true),
        rememberPlayerStatState(MockedModel.ZhishengPlayer),
        rememberPlayerStatState(MockedModel.HaganePlayer),
        rememberPlayerStatState(MockedModel.HaganePlayer)
    )

    Window(
        onCloseRequest = ::exitApplication,
        state = rememberWindowState(size = DpSize(1920.dp, 1080.dp), position = WindowPosition(0.dp, 0.dp)),
        alwaysOnTop = false,
        title = "PLG Live UI",
        undecorated = true,
        transparent = true,
        icon = null
    ) {
        window.minimumSize = Dimension(1920, 1080)

        LiveUITheme {
            LiveUI(roundAreaState, doraAreaState, playersAreaState)
        }
    }

    KtorServerUpdateScope { packet ->
        packet.roundArea?.let { (round, riichiCount, honbaCount) ->
            round?.let { roundAreaState.round = round }
            riichiCount?.let { roundAreaState.riichiCount = riichiCount }
            honbaCount?.let { roundAreaState.honbaCount = honbaCount }
        }
        packet.doraArea?.let { doraArea ->
            when (doraArea) {
                is DoraAreaPacket.Add -> doraAreaState.doraList.add(doraArea.tile)
                DoraAreaPacket.Clear -> doraAreaState.doraList.clear()
                is DoraAreaPacket.Remove -> doraAreaState.doraList.remove(doraArea.tile)
            }
        }
        packet.playersArea?.let { (playerStat1, playerStat2, playerStat3, playerStat4) ->
            val list = listOf(playerStat1, playerStat2, playerStat3, playerStat4)
            for ((index, stat) in list.withIndex()) {
                if (stat == null) continue
                val state = playersAreaState.playerStatStates[index]
                stat.player?.let { state.player = it }
                stat.dealer?.let { state.dealer = it }
                stat.riichi?.let { state.riichi = it }
                stat.score?.let { state.score = it }
                stat.op?.let {
                    when (it) {
                        is PlayerStatOp.StartScoreDiff -> {
                            state.startScoreDiff(it.handScoreDiff, it.tableScoreDiff)
                        }
                        is PlayerStatOp.StartSummary -> {
                            state.startSummary(it.yakuList, it.han)
                        }
                    }
                }
            }
        }
    }

    LaunchedEffect(Unit) {

    }
}