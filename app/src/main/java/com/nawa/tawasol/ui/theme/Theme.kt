package com.nawa.tawasol.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColors = darkColorScheme(
    primary = AccentLime,                    // 99F222
    onPrimary = Color(0xFF152533),
    primaryContainer = Color(0xFF2F4A14),
    onPrimaryContainer = PrimaryContainer,   // E9F9CC
    secondary = PrimaryBorder,               // CBEA94
    onSecondary = Color(0xFF152533),
    secondaryContainer = Color(0xFF1F3246),
    onSecondaryContainer = Color(0xFFE6EDF3),
    tertiary = Color(0xFFF3C968),
    onTertiary = Color(0xFF3F2900),
    tertiaryContainer = Color(0xFF5A3C00),
    onTertiaryContainer = WarningContainer,
    background = Color(0xFF0F1A24),
    onBackground = Color(0xFFE6EDF3),
    surface = Color(0xFF152533),
    onSurface = Color(0xFFE6EDF3),
    surfaceContainer = Color(0xFF152533),
    surfaceVariant = Color(0xFF1F3246),
    onSurfaceVariant = Color(0xFFB5C2CE),
    outline = Color(0xFF3E5063),
    outlineVariant = Color(0xFF2A3C4E),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF5C0F0B),
    errorContainer = Color(0xFF5C1A16),
    onErrorContainer = Color(0xFFFFDAD6),
)

private val LightColors = lightColorScheme(
    primary = Primary,                       // 152533 كحلي
    onPrimary = Color.White,
    primaryContainer = PrimaryContainer,     // E9F9CC
    onPrimaryContainer = TextPrimary,
    secondary = AccentLime,                  // 99F222
    onSecondary = Primary,
    secondaryContainer = PrimaryBorder,      // CBEA94
    onSecondaryContainer = Primary,
    tertiary = WarningText,
    onTertiary = Color.White,
    tertiaryContainer = WarningContainer,
    onTertiaryContainer = WarningText,
    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariant,
    surfaceContainer = SurfaceSubtle,
    onSurfaceVariant = TextSecondary,
    outline = Outline,
    outlineVariant = OutlineVariant,
    error = ErrorText,
    onError = Color.White,
    errorContainer = Color(0xFFFBE3E0),
    onErrorContainer = ErrorText,
)

@Composable
fun TawasolTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}