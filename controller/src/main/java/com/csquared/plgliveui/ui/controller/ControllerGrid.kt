package com.csquared.plgliveui.ui.controller

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.csquared.plgliveui.ui.extension.plus

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun ControllerGrid(contentPadding: PaddingValues) {
    BoxWithConstraints(Modifier.fillMaxSize(), propagateMinConstraints = true) {
        val itemSpan = if (maxWidth < 600.dp) 3 else 1
        LazyVerticalGrid(
            contentPadding = contentPadding + PaddingValues(12.dp),
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(itemSpan) }) {
                RoundCard()
            }
            item(span = { GridItemSpan(itemSpan) }) {
                RiichiStickCard()
            }
            item(span = { GridItemSpan(itemSpan) }) {
                HonbaStickCard()
            }
            item(span = { GridItemSpan(3) }) {
                PlayersCard()
            }
        }
    }
}