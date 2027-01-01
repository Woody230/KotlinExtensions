package com.bselzer.ktx.compose.ui.graphics.color

import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class ColorParsingTests {
    /** Verifies that six character hex values receive a full alpha. */
    @Test
    fun color_WithRgbHex_AddsFullAlpha() {
        // Act
        val color = Hex("ff0000").color()

        // Assert
        assertEquals(Color.Red, color)
    }

    /** Verifies that a leading hash and alpha are supported. */
    @Test
    fun color_WithArgbHex_SupportsHashPrefix() {
        // Act / Assert
        assertEquals(Color.Red, Hex("#ffff0000").color())
        assertEquals(Color.Green, Hex("00ff00").color())
        assertEquals(Color.Blue, Hex("#0000ff").color())
    }

    /** Verifies that invalid hex values throw a descriptive error. */
    @Test
    fun color_WithInvalidHex_Throws() {
        // Act
        val exception = assertFailsWith<IllegalStateException> {
            Hex("invalid").color()
        }

        // Assert
        assertEquals(true, exception.message?.contains("length of 7 but a length of 6 or 8 is required"))
    }

    /** Verifies that invalid hex values convert to null. */
    @Test
    fun colorOrNull_WithInvalidHex_ReturnsNull() {
        // Act / Assert
        assertNull(Hex("invalid").colorOrNull())
        assertNull(Hex("12345").colorOrNull())
        assertEquals(Color.Red, Hex("ff0000").colorOrNull())
    }

    /** Verifies that hyperlink colors depend on the theme brightness. */
    @Test
    fun hyperlink_ReturnsThemeColor() {
        // Act / Assert
        assertEquals(Color(6, 69, 173), lightColors().hyperlink())
        assertEquals(Color(0, 255, 255), darkColors().hyperlink())
    }
}
