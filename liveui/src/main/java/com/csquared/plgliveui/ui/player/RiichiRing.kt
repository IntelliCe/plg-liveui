package com.csquared.plgliveui.ui.player

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RiichiRing() {
    var boxSize by remember { mutableStateOf(Size.Zero) }
    val infiniteTransition = rememberInfiniteTransition()
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )
    val brush = Brush.linearGradient(
        0f to Color(0xFFCA0205), 0.5f to Color(0xFFCA0205), 0.50001f to Color.White, 1f to Color.White,
        start = run {
            val cx = boxSize.width / 2f
            val cy = boxSize.height / 2f
            val r = minOf(cx, cy)
            Offset(
                cx + r * cos(Math.toRadians(angle.toDouble())).toFloat(),
                cy + r * sin(Math.toRadians(angle.toDouble())).toFloat()
            )
        },
        end = run {
            val cx = boxSize.width / 2f
            val cy = boxSize.height / 2f
            val r = minOf(cx, cy)
            Offset(
                cx - r * cos(Math.toRadians(angle.toDouble())).toFloat(),
                cy - r * sin(Math.toRadians(angle.toDouble())).toFloat()
            )
        }
    )

    Box(
        Modifier.fillMaxSize()
            .padding(top = 50.dp)
            .border(5.dp, brush, RoundedCornerShape(38.dp))
            .onSizeChanged { boxSize = it.toSize() }
    )
}