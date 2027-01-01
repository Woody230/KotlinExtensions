package com.bselzer.ktx.geometry.dimension.bi.position

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class Point2DTests {
    /** Verifies that zero coordinates are considered the default. */
    @Test
    fun isDefault_WithZeroCoordinates_ReturnsTrue() {
        // Arrange
        val coordinates = Point2D()

        // Act / Assert
        assertTrue(coordinates.isDefault)
    }

    /** Verifies that non-zero coordinates are not considered the default. */
    @Test
    fun isDefault_WithNonZeroCoordinates_ReturnsFalse() {
        // Act / Assert
        assertFalse(Point2D(x = 1.0).isDefault)
        assertFalse(Point2D(y = 1.0).isDefault)
    }

    /** Verifies that coordinates convert into a point. */
    @Test
    fun toPoint2D_ConvertsCoordinates() {
        // Arrange
        val coordinates = object : Coordinates2D {
            override val x: Double = 1.0
            override val y: Double = 2.0
        }

        // Act
        val point = coordinates.toPoint2D()

        // Assert
        assertEquals(Point2D(1.0, 2.0), point)
    }

    /** Verifies that a point returns itself when converted to a point. */
    @Test
    fun toPoint2D_OnPoint_ReturnsSameInstance() {
        // Arrange
        val point = Point2D(1.0, 2.0)

        // Act
        val result = point.toPoint2D()

        // Assert
        assertSame(point, result)
    }

    /** Verifies the point string representation. */
    @Test
    fun toString_FormatsPoint() {
        // Act / Assert
        assertEquals("[1.0,2.0]", Point2D(1.0, 2.0).toString())
    }
}
