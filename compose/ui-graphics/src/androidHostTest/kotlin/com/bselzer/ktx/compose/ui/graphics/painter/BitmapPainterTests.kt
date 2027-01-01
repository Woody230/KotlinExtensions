package com.bselzer.ktx.compose.ui.graphics.painter

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.unit.IntOffset
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import java.util.Base64
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class BitmapPainterTests {
    /** Verifies that null bytes produce no painter. */
    @Test
    fun toPainterOrNull_WithNull_ReturnsNull() {
        // Act
        val painter = (null as ByteArray?).toPainterOrNull()

        // Assert
        assertNull(painter)
    }

    /** Verifies that empty bytes produce no painter. */
    @Test
    fun toPainterOrNull_WithEmptyBytes_ReturnsNull() {
        // Act
        val painter = ByteArray(0).toPainterOrNull()

        // Assert
        assertNull(painter)
    }

    /** Verifies that a valid PNG round trips and forwards the source offset and filter quality. */
    @Test
    fun toPainterOrNull_WithValidPng_ForwardsOptions() {
        // Arrange
        val bytes = Base64.getDecoder().decode(ONE_PIXEL_PNG)

        // Act
        val painter = bytes.toPainterOrNull(
            srcOffset = IntOffset(1, 2),
            filterQuality = FilterQuality.High
        )

        // Assert
        val result = assertNotNull(painter)
        assertEquals(Size(1f, 1f), result.intrinsicSize)
        assertTrue(result.toString().contains("srcOffset=(1, 2)"))
        assertTrue(result.toString().contains("filterQuality=High"))
    }

    /** Verifies that the default painter uses the origin offset and low filter quality. */
    @Test
    fun toPainterOrNull_WithValidPng_UsesDefaults() {
        // Arrange
        val bytes = Base64.getDecoder().decode(ONE_PIXEL_PNG)

        // Act
        val painter = bytes.toPainterOrNull()

        // Assert
        val result = assertNotNull(painter)
        assertEquals(Size(1f, 1f), result.intrinsicSize)
        assertTrue(result.toString().contains("srcOffset=(0, 0)"))
        assertTrue(result.toString().contains("filterQuality=Low"))
    }

    private companion object {
        const val ONE_PIXEL_PNG =
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+A8AAQUBAScY42YAAAAASUVORK5CYII="
    }
}
