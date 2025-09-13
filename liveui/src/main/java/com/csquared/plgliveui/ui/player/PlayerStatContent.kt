package com.csquared.plgliveui.ui.player

import androidx.compose.animation.*
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.csquared.plgliveui.extensions.alpha
import com.csquared.plgliveui.extensions.rememberUpdatedNonNullState
import com.csquared.plgliveui.extensions.toCommaString
import com.csquared.plgliveui.extensions.toSignedString
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File
import javax.imageio.ImageIO

@Composable
fun PlayerStatContent(state: PlayerStatState) {
    var scoreDiff by remember { mutableStateOf<ScoreDiff?>(null) }
    var summary by remember { mutableStateOf<Summary?>(null) }

    val containerWidth by animateDpAsState(
        if (summary != null) 1800.dp else if (state.dealer) 465.dp else 420.dp,
        tween(1500)
    )
    val photoSize by animateDpAsState(if (state.dealer) 250.dp else 190.dp, tween(1500))
    val contentOffsetX by animateDpAsState(if (state.dealer) 245.dp else 200.dp, tween(1500))
    val borderWidth by animateDpAsState(if (state.dealer) 5.dp else 3.dp, tween(1500))
    val borderColor by animateColorAsState(if (state.dealer) Color.White else Color.White.alpha(0.3f), tween(1500))

    val coroutineScope = rememberCoroutineScope()

    Box(
        Modifier
            .padding(12.dp)
            .size(containerWidth, 250.dp)
            .clip(RoundedCornerShape(30.dp))
            .clickable {
                coroutineScope.launch { state.startScoreDiff(-32000, 0) }
            }
    ) {
        Box(
            Modifier.fillMaxSize()
                .padding(top = 50.dp)
                .background(Color.Black.alpha(0.7f), RoundedCornerShape(30.dp))
        )
        state.player?.let { player ->
            val brush = Brush.verticalGradient(listOf(Color.Transparent, Color(player.color)))
            Box(
                Modifier.fillMaxSize()
                    .padding(top = 50.dp)
                    .background(brush, RoundedCornerShape(30.dp))
                    .border(borderWidth, borderColor, RoundedCornerShape(30.dp))
            )
            Image(
                bitmap = ImageIO.read(File(player.photoPath)).toComposeImageBitmap(),
                contentDescription = null,
                modifier = Modifier.align(Alignment.BottomStart)
                    .size(photoSize)
                    .offset(borderWidth, -borderWidth)
                    .clip(RoundedCornerShape(0.dp, 0.dp, 0.dp, 30.dp - borderWidth))
            )
        }
        Column(Modifier.align(Alignment.BottomStart).offset(x = contentOffsetX, y = (-20).dp)) {
            Box(contentAlignment = Alignment.BottomStart) {
                androidx.compose.animation.AnimatedVisibility(
                    visible = scoreDiff == null,
                    enter = slideInHorizontally { -100 } + fadeIn(),
                    exit = slideOutHorizontally { 100 } + fadeOut()
                ) {
                    Column {
                        Text(state.player?.title ?: "", fontSize = 18.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(state.player?.name ?: "", fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    }
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = scoreDiff != null,
                    enter = slideInHorizontally { -100 } + fadeIn(),
                    exit = slideOutVertically { 100 } + fadeOut()
                ) {
                    val data by rememberUpdatedNonNullState(scoreDiff)
                    Column {
                        Text(
                            data?.tableScoreDiff?.takeIf { it != 0 }?.toSignedString() ?: "",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = data?.tableScoreDiff?.let {
                                if (it < 0) Color(0xFFFF2727) else null
                            } ?: Color(0xFF00CD26),
                            modifier = Modifier.offset(y = 10.dp)
                        )
                        Text(
                            data?.handScoreDiff?.toSignedString() ?: "",
                            fontSize = 46.sp,
                            color = data?.handScoreDiff?.let {
                                if (it < 0) Color(0xFFFF2727) else null
                            } ?: Color(0xFF00CD26),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Box(
                Modifier.padding(top = 10.dp, bottom = 6.dp)
                    .size(200.dp, 3.dp)
                    .background(Color.White.alpha(0.3f), RoundedCornerShape(100))
            )
            val score by animateIntAsState(state.score, tween(2000))
            Text(score.toCommaString(), fontSize = 46.sp, fontWeight = FontWeight.Bold)
        }
        AnimatedVisibility(
            modifier = Modifier.align(Alignment.BottomStart),
            visible = summary != null,
            enter = EnterTransition.None,
            exit = fadeOut()
        ) {
            val data by rememberUpdatedNonNullState(summary)
            Box(
                Modifier.width(1800.dp - if (state.dealer) 465.dp else 420.dp)
                    .offset(x = if (state.dealer) 465.dp else 420.dp)
            ) {
                data?.let { PlayerStatSummary(it) }
            }
        }
    }

    LaunchedEffect(Unit) {
        state.scoreDiffEvent.collect { event ->
            scoreDiff = event
            delay(2000)
            scoreDiff = null
        }
    }
    LaunchedEffect(Unit) {
        state.summaryEvent.collect { event ->
            summary = event
            delay(4000)
            summary = null
        }
    }
}