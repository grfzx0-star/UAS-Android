package com.uas.android.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Shape and spacing tokens from the design document.
 *
 * Cards use a 12dp radius, text fields and password wells 8dp, and primary
 * buttons / pills the full 9999dp rounding.
 */
val UasShapes = Shapes(
    small = RoundedCornerShape(4.dp),      // rounded.sm
    medium = RoundedCornerShape(8.dp),     // rounded.DEFAULT — fields, wells
    large = RoundedCornerShape(12.dp),     // rounded.md — cards
    extraLarge = RoundedCornerShape(16.dp), // rounded.lg
)

object Radius {
    val sm = 4.dp
    val default = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val full = 9999.dp
}

object Dimens {
    val gutterXs = 4.dp
    val gutterSm = 8.dp
    val gutterMd = 16.dp
    val gutterLg = 24.dp
    val gutterXl = 32.dp

    /** Horizontal page padding on the 390dp base viewport. */
    val pageMargin = 16.dp

    /** Max content width on screens >= 768dp, so sliders stay comfortable. */
    val contentMaxWidth = 560.dp

    /** Structural hairline used instead of heavy elevation. */
    val outlineWidth = 1.dp
}

object Motion {
    /** Toggle switches, tab indicators. */
    const val STATE_CHANGE_MS = 120

    /** Strength bar fills. */
    const val STRENGTH_FILL_MS = 200
}
