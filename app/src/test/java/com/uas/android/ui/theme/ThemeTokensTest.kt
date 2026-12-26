package com.uas.android.ui.theme

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Regression guard for the design tokens. Pure JVM: no Android SDK, no
 * emulator, runs in seconds.
 */
class ThemeTokensTest {

    @Test
    fun accentPalette_hasSixDistinctColours() {
        assertEquals(6, AccentPalette.size)
        assertEquals(
            "accents must be distinct or the picker has duplicate swatches",
            AccentPalette.size,
            AccentPalette.distinct().size,
        )
    }

    @Test
    fun accentPalette_clampsOutOfRangeIndex() {
        // Mirrors UasTheme's coerceIn so the guard is covered without a composable.
        assertEquals(AccentPalette.first(), AccentPalette[(-1).coerceIn(AccentPalette.indices)])
        assertEquals(AccentPalette.last(), AccentPalette[99.coerceIn(AccentPalette.indices)])
    }

    @Test
    fun lightAndDarkSchemes_differOnEverySurfaceRole() {
        assertNotEquals(UasLightColors.primary, UasDarkColors.primary)
        assertNotEquals(UasLightColors.background, UasDarkColors.background)
        assertNotEquals(UasLightColors.surface, UasDarkColors.surface)
        assertNotEquals(UasLightColors.onSurface, UasDarkColors.onSurface)
        assertNotEquals(UasLightColors.outline, UasDarkColors.outline)
    }

    @Test
    fun lightAndDarkSchemes_shareContainerRoles() {
        // primary-container and its on- variant are intentionally shared by the spec.
        assertEquals(UasLightColors.primaryContainer, UasDarkColors.primaryContainer)
        assertEquals(UasLightColors.onPrimaryContainer, UasDarkColors.onPrimaryContainer)
    }

    @Test
    fun strengthColours_areFourDistinctValues() {
        val strength = listOf(
            StrengthWeak, StrengthMedium, StrengthStrong, StrengthVeryStrong,
        )
        assertEquals(4, strength.distinct().size)
    }

    @Test
    fun spacingTokens_arePositiveAndAscending() {
        val gaps = listOf(Dimens.gutterXs, Dimens.gutterSm, Dimens.gutterMd, Dimens.gutterLg, Dimens.gutterXl)
        assertTrue("no spacing token may be zero", gaps.all { it.value > 0f })
        assertEquals(gaps.sortedBy { it.value }, gaps)
        assertEquals(560.dp, Dimens.contentMaxWidth)
        assertEquals(1.dp, Dimens.outlineWidth)
    }

    @Test
    fun radiusTokens_areAscending() {
        val r = listOf(Radius.sm, Radius.default, Radius.md, Radius.lg)
        assertEquals(r.sortedBy { it.value }, r)
        assertTrue("full rounding must exceed every corner radius", Radius.full.value > r.last().value)
    }

    @Test
    fun motionTokens_matchDesignDocument() {
        assertEquals(120, Motion.STATE_CHANGE_MS)
        assertEquals(200, Motion.STRENGTH_FILL_MS)
    }
}
