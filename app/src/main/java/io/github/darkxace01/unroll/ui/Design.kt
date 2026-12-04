package io.github.darkxace01.unroll.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.github.darkxace01.unroll.R
import io.github.darkxace01.unroll.ui.greasepencil.StudioFonts

/**
 * Unroll's look: an editorial print studio. Warm paper, true-neutral ink, titles set in Instrument
 * Serif like a magazine, small facts (slide counts, file sizes) in Geist Mono, and the grease pencil red
 * kept for the one main action on a screen.
 */
object Design {
    val Paper = Color(0xFFF6F5F1)
    val Card = Color(0xFFFFFFFF)
    val Sunk = Color(0xFFECEAE5)
    val Ink = Color(0xFF141414)
    val Muted = Color(0xFF6B6A66)
    val Hairline = Color(0xFFDDDBD5)
    /** Grease pencil red on light backgrounds. */
    val Pencil = Color(0xFFD4432A)
    /** A warning or notice row: the pencil red washed out. */
    val PencilWash = Color(0xFFFBE9E4)

    /** The same studio at night: true-neutral greys, warm off-white ink, the brighter red for dark grounds. */
    object Night {
        val Paper = Color(0xFF151515)
        val Card = Color(0xFF1D1D1D)
        val Sunk = Color(0xFF262626)
        val Ink = Color(0xFFEDECE8)
        val Muted = Color(0xFF9E9C97)
        val Hairline = Color(0xFF2E2E2E)
        val Pencil = Color(0xFFE5553A)
        val PencilWash = Color(0xFF3A211B)
    }

    val Serif = FontFamily(
        Font(R.font.instrument_serif, FontWeight.Normal, FontStyle.Normal),
        Font(R.font.instrument_serif_italic, FontWeight.Normal, FontStyle.Italic),
    )
    val Mono = FontFamily(Font(R.font.geist_mono))
    val studio = StudioFonts(Serif, Mono)

    /** A small fact in mono: "7 slides · 12 photos". */
    val fact = TextStyle(fontFamily = Mono, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = 0.4.sp)

    private fun serif(size: Int, line: Int = size + 2, italic: Boolean = false) =
        TextStyle(fontFamily = Serif, fontSize = size.sp, lineHeight = line.sp, fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal, letterSpacing = (-0.2).sp)

    val typography = Typography().let { t ->
        t.copy(
            displayLarge = serif(56, 54), displayMedium = serif(46, 46), displaySmall = serif(38, 40),
            headlineLarge = serif(34, 36), headlineMedium = serif(30, 32), headlineSmall = serif(26, 28),
            titleLarge = serif(26, 28),
            titleMedium = t.titleMedium.copy(fontWeight = FontWeight.Medium),
            titleSmall = t.titleSmall.copy(fontWeight = FontWeight.Medium),
        )
    }
}
