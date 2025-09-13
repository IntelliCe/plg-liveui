package com.csquared.plgliveui.ui.player

import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.csquared.plgliveui.common.Han
import com.csquared.plgliveui.common.Player
import com.csquared.plgliveui.common.Yaku
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@Keep
@Stable
class PlayerStatState(player: Player?, dealer: Boolean, score: Int, riichi: Boolean) {
    var player by mutableStateOf(player)
    var dealer by mutableStateOf(dealer)
    var score by mutableStateOf(score)
    var riichi by mutableStateOf(riichi)

    private val _scoreDiffEvent = MutableSharedFlow<ScoreDiff>()
    val scoreDiffEvent = _scoreDiffEvent.asSharedFlow()
    suspend fun startScoreDiff(handScoreDiff: Int, tableScoreDiff: Int) {
        _scoreDiffEvent.emit(ScoreDiff(handScoreDiff, tableScoreDiff))
        delay(2000)
        score += handScoreDiff + tableScoreDiff
        delay(2000)
    }

    private val _summaryEvent = MutableSharedFlow<Summary>()
    val summaryEvent = _summaryEvent.asSharedFlow()
    suspend fun startSummary(yakuList: List<Yaku>, han: Han) {
        _summaryEvent.emit(Summary(yakuList, han))
        delay(4000)
    }
}

@Stable
data class ScoreDiff(val handScoreDiff: Int, val tableScoreDiff: Int)

@Stable
data class Summary(val yakuList: List<Yaku>, val han: Han)

@Composable
fun rememberPlayerStatState(
    player: Player? = null,
    dealer: Boolean = false,
    score: Int = 25000,
    riichi: Boolean = false
) = remember { PlayerStatState(player, dealer, score, riichi) }