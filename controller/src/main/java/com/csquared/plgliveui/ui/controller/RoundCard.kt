package com.csquared.plgliveui.ui.controller

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.csquared.plgliveui.common.Round

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RoundCard() {
    Card(
        Modifier
            .fillMaxWidth()
            .height(240.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Box(Modifier.padding(16.dp)) {
            Text("局", style = MaterialTheme.typography.titleSmallEmphasized, color = MaterialTheme.colorScheme.primary)
            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.weight(1f)) {
                    Text(
                        Round.EAST1.displayName,
                        style = MaterialTheme.typography.headlineLargeEmphasized,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    var selectedIndex by remember { mutableIntStateOf(0) }
                    val options = Round.entries.take(4)
                    SmallIconButton(Icons.Rounded.ChevronLeft) { }
                    Spacer(Modifier.width(2.dp))
                    options.forEachIndexed { index, round ->
                        NormalToggleButton(
                            checked = selectedIndex == index,
                            onCheckedChange = { selectedIndex = index },
                            index = index to options.size
                        ) {
                            Text(round.displayName.take(2))
                        }
                    }
                    Spacer(Modifier.width(2.dp))
                    SmallIconButton(Icons.Rounded.ChevronRight) { }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MainButton("上一局", icon = Icons.AutoMirrored.Rounded.ArrowForward, direction = LayoutDirection.Rtl) { }
                    MainButton("下一局", icon = Icons.AutoMirrored.Rounded.ArrowForward) { }
                }
            }
        }
    }
}