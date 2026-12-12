package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DimoDarkColorScheme = darkColorScheme(
    primary = DimoElectricBlue,
    onPrimary = DimoWhite,
    primaryContainer = Color(0xFF1A3A7A),
    onPrimaryContainer = DimoWhite,
    secondary = DimoPrimaryPurple,
    onSecondary = DimoWhite,
    secondaryContainer = Color(0xFF311B6E),
    onSecondaryContainer = DimoSecondaryLavender,
    tertiary = DimoSecondaryLavender,
    onTertiary = DimoDarkNavy,
    background = DimoDarkNavy,
    onBackground = DimoWhite,
    surface = DimoCardDark,
    onSurface = DimoWhite,
    surfaceVariant = DimoCardDarkElevated,
    onSurfaceVariant = Color(0xFFB7C0E3),
    outline = DimoBorderDark,
    error = DimoError,
    onError = DimoWhite,
    errorContainer = DimoErrorContainer,
    onErrorContainer = Color(0xFFFFDAD6)
)

private val DimoLightColorScheme = lightColorScheme(
    primary = DimoElectricBlue,
    onPrimary = DimoWhite,
    primaryContainer = Color(0xFFDCE8FF),
    onPrimaryContainer = Color(0xFF0A2A66),
    secondary = DimoPrimaryPurple,
    onSecondary = DimoWhite,
    secondaryContainer = Color(0xFFEDE6FF),
    onSecondaryContainer = Color(0xFF2B0F70),
    tertiary = DimoSecondaryLavender,
    onTertiary = DimoLightText,
    background = DimoLightBg,
    onBackground = DimoLightText,
    surface = DimoLightCard,
    onSurface = DimoLightText,
    surfaceVariant = DimoLightSurfaceVariant,
    onSurfaceVariant = DimoLightMuted,
    outline = DimoLightBorder,
    error = DimoError,
    onError = DimoWhite,
    errorContainer = Color(0xFFFFE5E5),
    onErrorContainer = Color(0xFF7F1D1D)
)

val DimoShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun DimoTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DimoDarkColorScheme else DimoLightColorScheme

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = DimoTypography,
            shapes = DimoShapes,
            content = content
        )
    }
}
