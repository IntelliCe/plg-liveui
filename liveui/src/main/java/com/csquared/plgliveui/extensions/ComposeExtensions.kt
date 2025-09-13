package com.csquared.plgliveui.extensions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun <T> rememberUpdatedNonNullState(newValue: T): State<T> = remember {
    mutableStateOf(newValue)
}.apply { newValue?.let { value = it } }