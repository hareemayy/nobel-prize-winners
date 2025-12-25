package com.hareem.nobelprizewinners.ui.theme

import android.app.Activity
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

private val LightColorScheme = lightColorScheme(
    primary = GoldenPrimary,
    onPrimary = TextDark,
    primaryContainer = GoldenSecondary,
    onPrimaryContainer = TextDark,
    secondary = GoldenTertiary,
    onSecondary = TextLight,
    secondaryContainer = ChampagneGold,
    onSecondaryContainer = TextDark,
    tertiary = OldGold,
    onTertiary = TextLight,
    tertiaryContainer = GoldenSecondary,
    onTertiaryContainer = TextDark,
    error = ErrorRed,
    onError = TextLight,
    background = GoldenBackground,
    onBackground = TextDark,
    surface = GoldenSurface,
    onSurface = TextDark,
    surfaceVariant = ChampagneGold,
    onSurfaceVariant = TextGolden,
    outline = OldGold
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkGoldenPrimary,
    onPrimary = TextLight,
    primaryContainer = DarkGoldenSecondary,
    onPrimaryContainer = GoldenSecondary,
    secondary = DarkGoldenTertiary,
    onSecondary = TextDark,
    secondaryContainer = DarkGoldenSecondary,
    onSecondaryContainer = GoldenSecondary,
    tertiary = AccentGold,
    onTertiary = TextDark,
    tertiaryContainer = DarkGoldenSecondary,
    onTertiaryContainer = GoldenSecondary,
    error = ErrorRed,
    onError = TextLight,
    background = DarkBackground,
    onBackground = TextLight,
    surface = DarkSurface,
    onSurface = TextLight,
    surfaceVariant = DarkGoldenSecondary,
    onSurfaceVariant = GoldenSecondary,
    outline = DarkGoldenPrimary
)

private val GoldenColorScheme = lightColorScheme(
    primary = LuxuryGold,
    onPrimary = TextDark,
    primaryContainer = ChampagneGold,
    onPrimaryContainer = TextDark,
    secondary = MetallicGold,
    onSecondary = TextDark,
    secondaryContainer = GoldenSecondary,
    onSecondaryContainer = TextDark,
    tertiary = RoseGold,
    onTertiary = TextLight,
    tertiaryContainer = ChampagneGold,
    onTertiaryContainer = TextDark,
    error = ErrorRed,
    onError = TextLight,
    background = Color(0xFFFFFBF0),
    onBackground = TextDark,
    surface = Color(0xFFFFF8E1),
    onSurface = TextDark,
    surfaceVariant = ChampagneGold,
    onSurfaceVariant = TextGolden,
    outline = MetallicGold
)

@Composable
fun NobelPrizeWinnersTheme(
    theme: String = "golden",
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (theme == "dark") dynamicDarkColorScheme(context) 
            else dynamicLightColorScheme(context)
        }
        theme == "dark" -> DarkColorScheme
        theme == "light" -> LightColorScheme
        else -> GoldenColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}