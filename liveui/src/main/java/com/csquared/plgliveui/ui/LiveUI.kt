package com.csquared.plgliveui.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.csquared.plgliveui.extensions.alpha
import com.csquared.plgliveui.ui.dora.DoraArea
import com.csquared.plgliveui.ui.dora.DoraAreaState
import com.csquared.plgliveui.ui.player.PlayersArea
import com.csquared.plgliveui.ui.player.PlayersAreaState
import liveui.round.RoundArea
import com.csquared.plgliveui.ui.round.RoundAreaState

@Composable
fun LiveUI(
    roundAreaState: RoundAreaState,
    doraAreaState: DoraAreaState,
    playersAreaState: PlayersAreaState
) {
    Box(Modifier.fillMaxSize()) {
        Box(Modifier.offset(34.dp, 30.dp)) {
            Row {
                RoundArea(roundAreaState)
                Spacer(Modifier.width(20.dp))
                DoraArea(doraAreaState)
            }
        }
        Box(
            Modifier.align(Alignment.BottomStart)
                .fillMaxWidth()
                .height(230.dp)
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.alpha(0.6f))))
        )
        Box(Modifier.align(Alignment.BottomStart).offset(x = 46.dp, y = (-30).dp)) {
            Row {
                PlayersArea(playersAreaState)
            }
        }
    }
}
