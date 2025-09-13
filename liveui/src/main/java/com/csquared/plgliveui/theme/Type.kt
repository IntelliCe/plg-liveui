package com.csquared.plgliveui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import com.csquared.plgliveui.resources.*

val AppFontFamily
    @Composable get() = FontFamily(
        Font(Res.font.xh_light, FontWeight.Light, FontStyle.Normal),
        Font(Res.font.xh_regular, FontWeight.Normal, FontStyle.Normal),
        Font(Res.font.xh_bold, FontWeight.Bold, FontStyle.Normal)
    )

private val DefaultTypography = Typography()

val Typography
    @Composable get() = Typography(
        displayLarge = DefaultTypography.displayLarge.copy(fontFamily = AppFontFamily),
        displayMedium = DefaultTypography.displayMedium.copy(fontFamily = AppFontFamily),
        displaySmall = DefaultTypography.displaySmall.copy(fontFamily = AppFontFamily),
        headlineLarge = DefaultTypography.headlineLarge.copy(fontFamily = AppFontFamily),
        headlineMedium = DefaultTypography.headlineMedium.copy(fontFamily = AppFontFamily),
        headlineSmall = DefaultTypography.headlineSmall.copy(fontFamily = AppFontFamily),
        titleLarge = DefaultTypography.titleLarge.copy(fontFamily = AppFontFamily),
        titleMedium = DefaultTypography.titleMedium.copy(fontFamily = AppFontFamily),
        titleSmall = DefaultTypography.titleSmall.copy(fontFamily = AppFontFamily),
        bodyLarge = DefaultTypography.bodyLarge.copy(fontFamily = AppFontFamily),
        bodyMedium = DefaultTypography.bodyMedium.copy(fontFamily = AppFontFamily),
        bodySmall = DefaultTypography.bodySmall.copy(fontFamily = AppFontFamily),
        labelLarge = DefaultTypography.labelLarge.copy(fontFamily = AppFontFamily),
        labelMedium = DefaultTypography.labelMedium.copy(fontFamily = AppFontFamily),
        labelSmall = DefaultTypography.labelSmall.copy(fontFamily = AppFontFamily)
    )