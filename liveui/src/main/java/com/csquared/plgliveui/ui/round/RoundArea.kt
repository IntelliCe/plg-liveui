package liveui.round

import androidx.compose.animation.*
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.csquared.plgliveui.extensions.alpha
import com.csquared.plgliveui.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import com.csquared.plgliveui.theme.LiveUITheme
import com.csquared.plgliveui.ui.round.RoundAreaState
import com.csquared.plgliveui.ui.round.rememberRoundAreaState

@Composable
fun RoundArea(state: RoundAreaState) {
    Row(
        modifier = Modifier.height(100.dp)
            .background(Color.Black.alpha(0.7f), RoundedCornerShape(100))
            .border(3.dp, Color.White.alpha(0.3f), RoundedCornerShape(100)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(50.dp))
        AnimatedContent(
            targetState = state.round,
            transitionSpec = {
                if (targetState.ordinal > initialState.ordinal) {
                    slideInVertically { it } + fadeIn() togetherWith slideOutVertically { -it } + fadeOut()
                } else {
                    slideInVertically { -it } + fadeIn() togetherWith slideOutVertically { it } + fadeOut()
                }.using(SizeTransform(clip = false))
            }
        ) { targetRound ->
            Text(
                targetRound.displayName,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 10.sp
            )
        }
        Spacer(Modifier.width(20.dp))
        Box(
            Modifier.size(3.dp, 50.dp)
                .background(Color.White.alpha(0.3f), RoundedCornerShape(100))
        )
        Spacer(Modifier.width(34.dp))
        Stick(state.riichiCount, Res.drawable.round_area_riichi_stick)
        Spacer(Modifier.width(30.dp))
        Stick(state.honbaCount, Res.drawable.round_area_honba_stick)
        Spacer(Modifier.width(50.dp))
    }
}

@Composable
private fun Stick(count: Int, resource: DrawableResource) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AnimatedContent(
            targetState = count,
            transitionSpec = {
                if (targetState > initialState) {
                    slideInVertically { it } + fadeIn() togetherWith slideOutVertically { -it } + fadeOut()
                } else {
                    slideInVertically { -it } + fadeIn() togetherWith slideOutVertically { it } + fadeOut()
                }.using(SizeTransform(clip = false))
            }
        ) { targetCount ->
            Text(
                targetCount.toString(),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.offset(y = 8.dp)
            )
        }
        Image(
            painterResource(resource),
            contentDescription = null,
            modifier = Modifier.size(57.dp, 38.dp)
        )
    }
}

@Preview
@Composable
fun RoundAreaPreview() {
    LiveUITheme {
        RoundArea(rememberRoundAreaState())
    }
}