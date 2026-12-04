package com.enesduvan.duvanshotapp.ui.theme.color

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Brand Violet / Lavender Palette
val VioletPrimaryLight = Color(0xFF6D3DF5)
val VioletOnPrimaryLight = Color(0xFFFFFFFF)
val VioletPrimaryContainerLight = Color(0xFFEDE7FE)
val VioletOnPrimaryContainerLight = Color(0xFF24105E)

val VioletSecondaryLight = Color(0xFF5D5775)
val VioletOnSecondaryLight = Color(0xFFFFFFFF)
val VioletSecondaryContainerLight = Color(0xFFE6E1F4)
val VioletOnSecondaryContainerLight = Color(0xFF1E1930)

val VioletTertiaryLight = Color(0xFF7B4DA8)
val VioletOnTertiaryLight = Color(0xFFFFFFFF)
val VioletTertiaryContainerLight = Color(0xFFF3E6FF)
val VioletOnTertiaryContainerLight = Color(0xFF2E124D)

val BackgroundLight = Color(0xFFF7F6FB)
val OnBackgroundLight = Color(0xFF161422)
val SurfaceLight = Color(0xFFFFFFFF)
val OnSurfaceLight = Color(0xFF161422)
val SurfaceVariantLight = Color(0xFFF0EDF8)
val OnSurfaceVariantLight = Color(0xFF5E5A72)
val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceContainerLowLight = Color(0xFFF4F2FA)
val SurfaceContainerLight = Color(0xFFEEEAF7)
val SurfaceContainerHighLight = Color(0xFFE7E2F2)
val OutlineLight = Color(0xFFD6D0E6)
val OutlineVariantLight = Color(0xFFE8E4F3)

val ErrorLight = Color(0xFFD9383A)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFCE8E8)
val OnErrorContainerLight = Color(0xFF5C1113)

// Dark Palette
val VioletPrimaryDark = Color(0xFFA78BFA)
val VioletOnPrimaryDark = Color(0xFF1C0C4F)
val VioletPrimaryContainerDark = Color(0xFF312266)
val VioletOnPrimaryContainerDark = Color(0xFFEDE7FE)

val VioletSecondaryDark = Color(0xFFC5BFE0)
val VioletOnSecondaryDark = Color(0xFF2B2542)
val VioletSecondaryContainerDark = Color(0xFF262238)
val VioletOnSecondaryContainerDark = Color(0xFFE6E1F4)

val VioletTertiaryDark = Color(0xFFD5B4F5)
val VioletOnTertiaryDark = Color(0xFF39195C)
val VioletTertiaryContainerDark = Color(0xFF422763)
val VioletOnTertiaryContainerDark = Color(0xFFF3E6FF)

val BackgroundDark = Color(0xFF0E0D14)
val OnBackgroundDark = Color(0xFFF2EFFA)
val SurfaceDark = Color(0xFF171522)
val OnSurfaceDark = Color(0xFFF2EFFA)
val SurfaceVariantDark = Color(0xFF211E30)
val OnSurfaceVariantDark = Color(0xFFACA6C4)
val SurfaceContainerLowestDark = Color(0xFF12101B)
val SurfaceContainerLowDark = Color(0xFF1A1826)
val SurfaceContainerDark = Color(0xFF211E30)
val SurfaceContainerHighDark = Color(0xFF2A263D)
val OutlineDark = Color(0xFF3B3654)
val OutlineVariantDark = Color(0xFF2A263E)

val ErrorDark = Color(0xFFF87171)
val OnErrorDark = Color(0xFF470B0C)
val ErrorContainerDark = Color(0xFF3E181B)
val OnErrorContainerDark = Color(0xFFFECACA)

@Immutable
data class AccentPair(
    val container: Color,
    val containerWave: Color,
    val accent: Color,
    val onContainer: Color,
    val badgeContainer: Color
)

@Immutable
data class AppCustomColors(
    val brandGradientStart: Color,
    val brandGradientEnd: Color,
    val cardBorder: Color,
    val subtleGlow: Color,
    val success: AccentPair,
    val invoice: AccentPair,
    val travel: AccentPair,
    val health: AccentPair,
    val shopping: AccentPair,
    val work: AccentPair,
    val social: AccentPair,
    val notes: AccentPair,
    val reservation: AccentPair,
    val other: AccentPair,
    val premiumGold: Color,
    val premiumContainer: Color,
    val highlightMatch: Color
)

val LightCustomColors = AppCustomColors(
    brandGradientStart = Color(0xFF6D3DF5),
    brandGradientEnd = Color(0xFFA27BFF),
    cardBorder = Color(0xFFE6E2F3),
    subtleGlow = Color(0x268B5CF6),
    success = AccentPair(
        container = Color(0xFFEAF9F0),
        containerWave = Color(0xFFD5F2E1),
        accent = Color(0xFF16A34A),
        onContainer = Color(0xFF0E5327),
        badgeContainer = Color(0xFFDCFCE7)
    ),
    invoice = AccentPair(
        container = Color(0xFFFFF4EA),
        containerWave = Color(0xFFFDE6D2),
        accent = Color(0xFFEA6A15),
        onContainer = Color(0xFF6B2F08),
        badgeContainer = Color(0xFFFFE7D4)
    ),
    travel = AccentPair(
        container = Color(0xFFEBF4FF),
        containerWave = Color(0xFFD8E9FF),
        accent = Color(0xFF1D7AFC),
        onContainer = Color(0xFF0E3975),
        badgeContainer = Color(0xFFDBEAFE)
    ),
    health = AccentPair(
        container = Color(0xFFE8FAF5),
        containerWave = Color(0xFFD0F3EA),
        accent = Color(0xFF0D9488),
        onContainer = Color(0xFF0B4B45),
        badgeContainer = Color(0xFFCCFBF1)
    ),
    shopping = AccentPair(
        container = Color(0xFFFFF0ED),
        containerWave = Color(0xFFFEDFD8),
        accent = Color(0xFFE14B32),
        onContainer = Color(0xFF6D1E12),
        badgeContainer = Color(0xFFFFE1DB)
    ),
    work = AccentPair(
        container = Color(0xFFEEF0FF),
        containerWave = Color(0xFFDCE1FF),
        accent = Color(0xFF4F46E5),
        onContainer = Color(0xFF231F6B),
        badgeContainer = Color(0xFFE0E7FF)
    ),
    social = AccentPair(
        container = Color(0xFFFDF0F8),
        containerWave = Color(0xFFFADCEE),
        accent = Color(0xFFDB2777),
        onContainer = Color(0xFF69123B),
        badgeContainer = Color(0xFFFCE7F3)
    ),
    notes = AccentPair(
        container = Color(0xFFF2F7EE),
        containerWave = Color(0xFFE2EEDB),
        accent = Color(0xFF4D7C0F),
        onContainer = Color(0xFF263E08),
        badgeContainer = Color(0xFFECFCCB)
    ),
    reservation = AccentPair(
        container = Color(0xFFFFF8E6),
        containerWave = Color(0xFFFCEEC8),
        accent = Color(0xFFD97706),
        onContainer = Color(0xFF633603),
        badgeContainer = Color(0xFFFEF3C7)
    ),
    other = AccentPair(
        container = Color(0xFFF3F2F7),
        containerWave = Color(0xFFE5E3EE),
        accent = Color(0xFF64748B),
        onContainer = Color(0xFF334155),
        badgeContainer = Color(0xFFE2E8F0)
    ),
    premiumGold = Color(0xFFD97706),
    premiumContainer = Color(0xFFFFF6E0),
    highlightMatch = Color(0xFFE4D8FE)
)

val DarkCustomColors = AppCustomColors(
    brandGradientStart = Color(0xFF8B5CF6),
    brandGradientEnd = Color(0xFFC4B5FD),
    cardBorder = Color(0xFF2E2A42),
    subtleGlow = Color(0x337C3AED),
    success = AccentPair(
        container = Color(0xFF11291D),
        containerWave = Color(0xFF173827),
        accent = Color(0xFF4ADE80),
        onContainer = Color(0xFFBBF7D0),
        badgeContainer = Color(0xFF163C27)
    ),
    invoice = AccentPair(
        container = Color(0xFF2D1D12),
        containerWave = Color(0xFF3D2717),
        accent = Color(0xFFFB923C),
        onContainer = Color(0xFFFED7AA),
        badgeContainer = Color(0xFF422816)
    ),
    travel = AccentPair(
        container = Color(0xFF132238),
        containerWave = Color(0xFF192E4C),
        accent = Color(0xFF60A5FA),
        onContainer = Color(0xFFBFDBFE),
        badgeContainer = Color(0xFF1A3152)
    ),
    health = AccentPair(
        container = Color(0xFF102825),
        containerWave = Color(0xFF153732),
        accent = Color(0xFF2DD4BF),
        onContainer = Color(0xFF99F6E4),
        badgeContainer = Color(0xFF163B36)
    ),
    shopping = AccentPair(
        container = Color(0xFF2D1817),
        containerWave = Color(0xFF3E201E),
        accent = Color(0xFFFB7185),
        onContainer = Color(0xFFFECDD3),
        badgeContainer = Color(0xFF422120)
    ),
    work = AccentPair(
        container = Color(0xFF1B1D3B),
        containerWave = Color(0xFF232650),
        accent = Color(0xFF818CF8),
        onContainer = Color(0xFFC7D2FE),
        badgeContainer = Color(0xFF262A56)
    ),
    social = AccentPair(
        container = Color(0xFF2E1728),
        containerWave = Color(0xFF3E1F36),
        accent = Color(0xFFF472B6),
        onContainer = Color(0xFFFBCFE8),
        badgeContainer = Color(0xFF43213A)
    ),
    notes = AccentPair(
        container = Color(0xFF1A2516),
        containerWave = Color(0xFF24341E),
        accent = Color(0xFFA3E635),
        onContainer = Color(0xFFD9F99D),
        badgeContainer = Color(0xFF283A20)
    ),
    reservation = AccentPair(
        container = Color(0xFF2B2210),
        containerWave = Color(0xFF3B2E15),
        accent = Color(0xFFFBBF24),
        onContainer = Color(0xFFFDE68A),
        badgeContainer = Color(0xFF413316)
    ),
    other = AccentPair(
        container = Color(0xFF1E1D28),
        containerWave = Color(0xFF282636),
        accent = Color(0xFF94A3B8),
        onContainer = Color(0xFFCBD5E1),
        badgeContainer = Color(0xFF2B2A3A)
    ),
    premiumGold = Color(0xFFFBBF24),
    premiumContainer = Color(0xFF2F2512),
    highlightMatch = Color(0xFF463087)
)

val LocalCustomColors = staticCompositionLocalOf { LightCustomColors }
