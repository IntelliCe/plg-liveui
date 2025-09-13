package com.csquared.plgliveui.ui.dora

import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import com.csquared.plgliveui.common.Tile

@Keep
@Stable
class DoraAreaState(doraList: List<Tile>) {
    val doraList = doraList.toMutableStateList()
}

@Composable
fun rememberDoraAreaState(doraList: List<Tile> = emptyList()) = remember {
    DoraAreaState(doraList)
}