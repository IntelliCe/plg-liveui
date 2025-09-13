package com.csquared.plgliveui.ui.extension

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding

operator fun PaddingValues.plus(other: PaddingValues): PaddingValues {
    return PaddingValues(
        start = this.calculateStartPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr) +
                other.calculateStartPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr),
        top = this.calculateTopPadding() + other.calculateTopPadding(),
        end = this.calculateEndPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr) +
                other.calculateEndPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr),
        bottom = this.calculateBottomPadding() + other.calculateBottomPadding()
    )
}