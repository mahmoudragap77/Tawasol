package com.nawa.tawasol.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.nawa.tawasol.R

val IbmFont = FontFamily(
    Font(R.font.ibmfont, FontWeight.Normal)
)

private val base = Typography()

val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = IbmFont),
    displayMedium = base.displayMedium.copy(fontFamily = IbmFont),
    displaySmall = base.displaySmall.copy(fontFamily = IbmFont),
    headlineLarge = base.headlineLarge.copy(fontFamily = IbmFont),
    headlineMedium = base.headlineMedium.copy(fontFamily = IbmFont),
    headlineSmall = base.headlineSmall.copy(fontFamily = IbmFont),
    titleLarge = base.titleLarge.copy(fontFamily = IbmFont),
    titleMedium = base.titleMedium.copy(fontFamily = IbmFont),
    titleSmall = base.titleSmall.copy(fontFamily = IbmFont),
    bodyLarge = base.bodyLarge.copy(fontFamily = IbmFont),
    bodyMedium = base.bodyMedium.copy(fontFamily = IbmFont),
    bodySmall = base.bodySmall.copy(fontFamily = IbmFont),
    labelLarge = base.labelLarge.copy(fontFamily = IbmFont),
    labelMedium = base.labelMedium.copy(fontFamily = IbmFont),
    labelSmall = base.labelSmall.copy(fontFamily = IbmFont),
)