package com.csquared.plgliveui.extensions

fun Int.toSignedString() = if (this > 0) "+$this" else toString()

@Suppress("DefaultLocale")
fun Int.toCommaString(): String = String.format("%,d", this)