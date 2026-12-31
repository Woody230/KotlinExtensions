package com.bselzer.ktx.compose.ui.graphics.painter

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertNull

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
}
