package com.csquared.plgliveui.ui.controller

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.csquared.plgliveui.common.Yaku

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SummarySheet() {
    ModalBottomSheet(
        onDismissRequest = { },
        scrimColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.15f),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            TopAppBar(
                title = { Text("和了结算", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                subtitle = { Text("相公协会会长 · 吕 修钢") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    FilledIconButton(onClick = { }, modifier = Modifier.width(60.dp).padding(end = 8.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                        )
                    }
                }
            )
            Card(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("和了方式", style = MaterialTheme.typography.titleSmallEmphasized, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween)) {
                        NormalToggleButton(checked = false, onCheckedChange = { }, index = 0 to 4) {
                            Text("自摸")
                        }
                        NormalToggleButton(checked = false, onCheckedChange = { }, index = 1 to 4) {
                            Text("荣和 吕修钢")
                        }
                        NormalToggleButton(checked = false, onCheckedChange = { }, index = 2 to 4) {
                            Text("荣和 吕修钢")
                        }
                        NormalToggleButton(checked = false, onCheckedChange = { }, index = 3 to 4) {
                            Text("荣和 吕修钢")
                        }
                    }
                }
            }
            Card(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("和牌型", style = MaterialTheme.typography.titleSmallEmphasized, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    ) {
                        val options = Yaku::class.sealedSubclasses.mapNotNull { it.objectInstance }.sortedBy { it.han.index }
                        for ((index, yaku) in options.withIndex()) {
                            NormalWrappedToggleButton(checked = false, onCheckedChange = { }, index = index to options.size) {
                                Text(yaku.label)
                            }
                        }
                    }

                }
            }
        }
    }
}