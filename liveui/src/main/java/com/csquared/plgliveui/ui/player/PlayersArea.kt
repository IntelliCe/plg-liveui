package com.csquared.plgliveui.ui.player

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun PlayersArea(state: PlayersAreaState) {
    val localDensity = LocalDensity.current
    FreeRow {
        state.playerStatStates.forEachIndexed { index, playerStatState ->
            var visible by remember { mutableStateOf(false) }
            val alpha by animateFloatAsState(if (visible) 1f else 0f)
            var x by remember { mutableStateOf(0.dp) }
            val offsetX by animateDpAsState(
                if (state.spotlightedIndex == index) -x else 0.dp,
                tween(1500)
            )
            Box(
                modifier = Modifier.alpha(alpha)
                    .onGloballyPositioned {
                        with(localDensity) {
                            x = it.positionInParent().x.toDp()
                        }
                    }
                    .offset(x = offsetX)
            ) {
                PlayerStat(playerStatState)
            }

            LaunchedEffect(state.spotlightedIndex) {
                if (state.spotlightedIndex == null || state.spotlightedIndex == index) {
                    delay(1000)
                    visible = true
                } else {
                    visible = false
                }
            }
        }
    }
}

@Composable
fun FreeRow(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Layout(
        content = content,
        modifier = modifier
    ) { measurables, constraints ->
        val placeables = measurables.map { measurable ->
            measurable.measure(Constraints())
        }
        val height = placeables.maxOfOrNull { it.height } ?: 0
        layout(constraints.maxWidth, height) {
            var x = 0
            placeables.forEach {
                it.placeRelative(x, 0)
                x += it.width
            }
        }
    }
}
