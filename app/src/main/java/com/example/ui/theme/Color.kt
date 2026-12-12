package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Official DIMO Learning Brand Palette
val DimoElectricBlue = Color(0xFF2878FF)
val DimoPrimaryPurple = Color(0xFF7138F5)
val DimoSecondaryLavender = Color(0xFFA78BFA)
val DimoWhite = Color(0xFFFFFFFF)
val DimoDarkNavy = Color(0xFF080D29)
val DimoCardDark = Color(0xFF151C3D)
val DimoCardDarkElevated = Color(0xFF1D2754)
val DimoBorderDark = Color(0xFF2A366E)

// Light Mode Palette maintaining DIMO Identity
val DimoLightBg = Color(0xFFF4F7FF)
val DimoLightCard = Color(0xFFFFFFFF)
val DimoLightSurfaceVariant = Color(0xFFE9EEFF)
val DimoLightText = Color(0xFF0F1638)
val DimoLightMuted = Color(0xFF5A658A)
val DimoLightBorder = Color(0xFFD5DDF7)

// Semantic Status Colors
val DimoSuccess = Color(0xFF10B981)
val DimoSuccessContainer = Color(0xFF0D3B2E)
val DimoError = Color(0xFFEF4444)
val DimoErrorContainer = Color(0xFF47161B)
val DimoWarning = Color(0xFFF59E0B)
val DimoGold = Color(0xFFFBBF24)
val DimoCyan = Color(0xFF22D3EE)

// Brand Gradients
val DimoPrimaryGradient = Brush.linearGradient(
    colors = listOf(DimoElectricBlue, DimoPrimaryPurple)
)

val DimoGlowGradient = Brush.linearGradient(
    colors = listOf(DimoElectricBlue, DimoPrimaryPurple, DimoSecondaryLavender)
)

val DimoCardAccentGradient = Brush.verticalGradient(
    colors = listOf(DimoCardDarkElevated, DimoCardDark)
)
