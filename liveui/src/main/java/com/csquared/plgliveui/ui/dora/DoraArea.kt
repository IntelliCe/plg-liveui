package com.csquared.plgliveui.ui.dora

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.csquared.plgliveui.common.Tile
import com.csquared.plgliveui.extensions.alpha
import org.jetbrains.compose.resources.painterResource
import com.csquared.plgliveui.resources.*
import com.csquared.plgliveui.theme.LiveUITheme

@Composable
fun DoraArea(state: DoraAreaState) {
    Row(
        modifier = Modifier.height(100.dp)
            .background(Color.Black.alpha(0.7f), RoundedCornerShape(100))
            .clickable { if (state.doraList.size < 5) state.doraList.add(Tile.M1) else state.doraList.clear() }
            .border(3.dp, Color.White.alpha(0.3f), RoundedCornerShape(100)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(40.dp))
        Text("宝\n牌", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(Modifier.width(30.dp))
        Box(
            Modifier.size(3.dp, 50.dp)
                .background(Color.White.alpha(0.3f), RoundedCornerShape(100))
        )
        Spacer(Modifier.width(18.dp))
        for (slot in 0 until 5) {
            val dora = state.doraList.getOrNull(slot)
            AnimatedVisibility(dora != null) {
                Image(
                    painterResource(tileImageMap[dora] ?: Res.drawable.tile_na),
                    contentDescription = null,
                    modifier = Modifier.padding(start = 12.dp).size(56.dp, 74.dp)
                )
            }
        }
        Spacer(Modifier.width(50.dp))
    }
}

private val tileImageMap = mapOf(
    Tile.M0 to Res.drawable.tile_0m,
    Tile.M1 to Res.drawable.tile_1m,
    Tile.M2 to Res.drawable.tile_2m,
    Tile.M3 to Res.drawable.tile_3m,
    Tile.M4 to Res.drawable.tile_4m,
    Tile.M5 to Res.drawable.tile_5m,
    Tile.M6 to Res.drawable.tile_6m,
    Tile.M7 to Res.drawable.tile_7m,
    Tile.M8 to Res.drawable.tile_8m,
    Tile.M9 to Res.drawable.tile_9m,
    Tile.P0 to Res.drawable.tile_0p,
    Tile.P1 to Res.drawable.tile_1p,
    Tile.P2 to Res.drawable.tile_2p,
    Tile.P3 to Res.drawable.tile_3p,
    Tile.P4 to Res.drawable.tile_4p,
    Tile.P5 to Res.drawable.tile_5p,
    Tile.P6 to Res.drawable.tile_6p,
    Tile.P7 to Res.drawable.tile_7p,
    Tile.P8 to Res.drawable.tile_8p,
    Tile.P9 to Res.drawable.tile_9p,
    Tile.S0 to Res.drawable.tile_0s,
    Tile.S1 to Res.drawable.tile_1s,
    Tile.S2 to Res.drawable.tile_2s,
    Tile.S3 to Res.drawable.tile_3s,
    Tile.S4 to Res.drawable.tile_4s,
    Tile.S5 to Res.drawable.tile_5s,
    Tile.S6 to Res.drawable.tile_6s,
    Tile.S7 to Res.drawable.tile_7s,
    Tile.S8 to Res.drawable.tile_8s,
    Tile.S9 to Res.drawable.tile_9s,
    Tile.Z1 to Res.drawable.tile_1z,
    Tile.Z2 to Res.drawable.tile_2z,
    Tile.Z3 to Res.drawable.tile_3z,
    Tile.Z4 to Res.drawable.tile_4z,
    Tile.Z5 to Res.drawable.tile_5z,
    Tile.Z6 to Res.drawable.tile_6z,
    Tile.Z7 to Res.drawable.tile_7z
)

@Composable
@Preview
fun DoraAreaPreview() {
    LiveUITheme {
        DoraArea(rememberDoraAreaState(listOf(Tile.M1)))
    }
}