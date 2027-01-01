package com.bselzer.ktx.geometry.dimension.bi

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Size2DTests {
    /** Verifies that zero dimensions are considered the default. */
    @Test
    fun isDefault_WithZeroDimensions_ReturnsTrue() {
        // Arrange
        val size = Dimension2D()

        // Act / Assert
        assertTrue(size.isDefault)
        assertEquals(0.0, size.width)
        assertEquals(0.0, size.height)
    }

    /** Verifies that non-zero dimensions are not considered the default. */
    @Test
    fun isDefault_WithNonZeroDimensions_ReturnsFalse() {
        // Act / Assert
        assertFalse(Dimension2D(width = 1.0).isDefault)
        assertFalse(Dimension2D(height = 1.0).isDefault)
    }

    /** Verifies that a dimension formats as width x height. */
    @Test
    fun toString_FormatsDimensions() {
        // Act / Assert
        assertEquals("5.5x10.0", Dimension2D(5.5, 10.0).toString())
    }
}
