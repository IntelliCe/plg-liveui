package com.csquared.plgliveui.ui.player

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.csquared.plgliveui.extensions.alpha
import kotlinx.coroutines.delay

@Composable
fun PlayerStatSummary(summary: Summary) {
    val itemVisibilities = remember { mutableStateListOf<Boolean>() }

    Row(Modifier.fillMaxWidth().height(200.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f)) {
            FlowRow {
                val itemModifier = Modifier.padding(vertical = 10.dp).padding(start = 70.dp)
                for ((index, yaku) in summary.yakuList.withIndex()) {
                    val alpha by animateFloatAsState(if (itemVisibilities.getOrElse(index) { false }) 1f else 0f)
                    Text(
                        yaku.label,
                        fontWeight = FontWeight.Light,
                        fontSize = 36.sp,
                        modifier = itemModifier.alpha(alpha)
                    )
                }
            }
        }
        Box(
            Modifier.padding(top = 10.dp, bottom = 6.dp, start = 50.dp)
                .size(3.dp, 140.dp)
                .background(Color.White.alpha(0.3f), RoundedCornerShape(100))
        )
        Text(
            summary.han.label,
            fontWeight = FontWeight.Bold,
            fontSize = 48.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(320.dp).padding(end = 20.dp)
        )
    }

    LaunchedEffect(summary) {
        itemVisibilities.clear()
        summary.yakuList.forEach { _ -> itemVisibilities.add(false) }
        delay(500)
        summary.yakuList.indices.forEach {
            delay(150)
            itemVisibilities[it] = true
        }
    }
}