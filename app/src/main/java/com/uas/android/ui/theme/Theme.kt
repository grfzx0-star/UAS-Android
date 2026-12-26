package com.uas.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Root theme.
 *
 * Light and Dark schemes are both first-class: the scheme is chosen from the
 * system setting, then the user's accent choice overrides primary, secondary
 * and tertiary. Everything else comes from the design tokens.
 *
 * @param darkTheme follows the system setting by default.
 * @param accentIndex index into [AccentPalette]; out-of-range values are clamped.
 */
@Composable
fun UasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    accentIndex: Int = 0,
    content: @Composable () -> Unit,
) {
    val accent = AccentPalette[accentIndex.coerceIn(AccentPalette.indices)]
    val base = if (darkTheme) UasDarkColors else UasLightColors

    val scheme = base.copy(
        primary = accent,
        onPrimary = Color.White,
        secondary = accent,
        onSecondary = Color.White,
        tertiary = accent,
        onTertiary = Color.White,
    )

    MaterialTheme(
        colorScheme = scheme,
        typography = UasTypography,
        shapes = UasShapes,
        content = content,
    )
}
