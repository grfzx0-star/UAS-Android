package com.uas.android.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colour tokens from the Material 3 design system (see
 * docs: ciphervault_material_3_design_system.md).
 *
 * Values are transcribed one-to-one; do not tune them here without updating
 * the design document.
 */

// Semantic strength colours. Always paired with a label or icon in the UI —
// strength is never communicated by colour alone.
val StrengthWeak = Color(0xFFD32F2F)
val StrengthMedium = Color(0xFFD97706)
val StrengthStrong = Color(0xFF2E7D32)
val StrengthVeryStrong = Color(0xFF00695C)

// User-selectable accent palette. Preserved from the original screen so the
// accent picker keeps exactly the same six choices.
val AccentPalette = listOf(
    Color(0xFF3157D5),
    Color(0xFF008577),
    Color(0xFF8A45B6),
    Color(0xFFE05A36),
    Color(0xFFB04472),
    Color(0xFF394B59),
)

val UasLightColors = lightColorScheme(
    primary = Color(0xFF004E58),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF006874),
    onPrimaryContainer = Color(0xFF97E4F2),
    secondary = Color(0xFF486368),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCAE8ED),
    onSecondaryContainer = Color(0xFF193439),
    tertiary = Color(0xFF6A3B08),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF86521F),
    onTertiaryContainer = Color(0xFFFFCFA8),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    background = Color(0xFFF7FAFA),
    onBackground = Color(0xFF181C1D),
    surface = Color(0xFFF7FAFA),
    onSurface = Color(0xFF181C1D),
    surfaceVariant = Color(0xFFDAE4E6),
    onSurfaceVariant = Color(0xFF3F484A),
    outline = Color(0xFF6F797B),
    outlineVariant = Color(0xFFBEC8CA),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF1F4F5),
    surfaceContainer = Color(0xFFECEEEF),
    surfaceContainerHigh = Color(0xFFE6E9E9),
    surfaceContainerHighest = Color(0xFFE0E3E3),
)

val UasDarkColors = darkColorScheme(
    primary = Color(0xFF85D2E0),
    onPrimary = Color(0xFF00363D),
    primaryContainer = Color(0xFF006874),
    onPrimaryContainer = Color(0xFF97E4F2),
    secondary = Color(0xFFAFCCD1),
    onSecondary = Color(0xFF193439),
    secondaryContainer = Color(0xFF304B50),
    onSecondaryContainer = Color(0xFFCAE8ED),
    tertiary = Color(0xFFFDB87C),
    onTertiary = Color(0xFF4C2700),
    tertiaryContainer = Color(0xFF86521F),
    onTertiaryContainer = Color(0xFFFFCFA8),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF101415),
    onBackground = Color(0xFFE0E3E3),
    surface = Color(0xFF101415),
    onSurface = Color(0xFFE0E3E3),
    surfaceVariant = Color(0xFF3F484A),
    onSurfaceVariant = Color(0xFFBEC8CA),
    outline = Color(0xFF889294),
    outlineVariant = Color(0xFF3F484A),
    surfaceContainerLowest = Color(0xFF0B0F10),
    surfaceContainerLow = Color(0xFF181C1D),
    surfaceContainer = Color(0xFF1C2021),
    surfaceContainerHigh = Color(0xFF272B2B),
    surfaceContainerHighest = Color(0xFF323536),
)
