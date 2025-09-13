package com.csquared.plgliveui.ui.player

import androidx.compose.animation.*
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.csquared.plgliveui.common.MockedModel
import com.csquared.plgliveui.theme.LiveUITheme

@Composable
fun PlayerStat(state: PlayerStatState) {
    Box(Modifier.width(IntrinsicSize.Min).height(IntrinsicSize.Min)) {
        AnimatedVisibility(
            visible = state.riichi,
            enter = scaleIn(initialScale = 1.2f) + fadeIn(),
            exit = fadeOut()
        ) {
            RiichiRing()
        }
        PlayerStatContent(state)
    }
}

@Preview
@Composable
fun PlayerStatPreview() {
    LiveUITheme {
        PlayerStat(rememberPlayerStatState(MockedModel.HaganePlayer, false))
    }
}