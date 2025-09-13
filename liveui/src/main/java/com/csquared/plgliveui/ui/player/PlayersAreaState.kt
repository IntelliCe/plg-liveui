package com.csquared.plgliveui.ui.player

import androidx.annotation.Keep
import androidx.compose.runtime.*
import com.csquared.plgliveui.common.Han
import com.csquared.plgliveui.common.Yaku

@Keep
@Stable
class PlayersAreaState(
    playerStatState1: PlayerStatState,
    playerStatState2: PlayerStatState,
    playerStatState3: PlayerStatState,
    playerStatState4: PlayerStatState
) {
    var playerStatState1 by mutableStateOf(playerStatState1)
    var playerStatState2 by mutableStateOf(playerStatState2)
    var playerStatState3 by mutableStateOf(playerStatState3)
    var playerStatState4 by mutableStateOf(playerStatState4)

    val playerStatStates = listOf(
        playerStatState1, playerStatState2, playerStatState3, playerStatState4
    )
    var spotlightedIndex by mutableStateOf<Int?>(null)

    suspend fun startSummary(playerIndex: Int, yakuList: List<Yaku>, han: Han) {
        spotlightedIndex = playerIndex
        playerStatStates[playerIndex].startSummary(yakuList, han)
        spotlightedIndex = null
    }
}

@Composable
fun rememberPlayersAreaState(
    playerStatState1: PlayerStatState = rememberPlayerStatState(),
    playerStatState2: PlayerStatState = rememberPlayerStatState(),
    playerStatState3: PlayerStatState = rememberPlayerStatState(),
    playerStatState4: PlayerStatState = rememberPlayerStatState()
) = remember {
    PlayersAreaState(playerStatState1, playerStatState2, playerStatState3, playerStatState4)
}