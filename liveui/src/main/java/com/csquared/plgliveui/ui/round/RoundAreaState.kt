package com.csquared.plgliveui.ui.round

import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.csquared.plgliveui.common.Round

@Keep
@Stable
class RoundAreaState(round: Round, riichiCount: Int, honbaCount: Int) {
    var round by mutableStateOf(round)
    var riichiCount by mutableStateOf(riichiCount)
    var honbaCount by mutableStateOf(honbaCount)
}

@Composable
fun rememberRoundAreaState(
    round: Round = Round.EAST1,
    riichiCount: Int = 0,
    honbaCount: Int = 0
) = remember { RoundAreaState(round, riichiCount, honbaCount) }