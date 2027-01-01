package com.bselzer.ktx.geometry.dimension.bi.polygon

import com.bselzer.ktx.geometry.dimension.bi.position.Point2D
import kotlin.test.Test
import kotlin.test.assertEquals

class PolygonTests {
    /** Verifies that a digon contains its two points. */
    @Test
    fun digon_ContainsPoints() {
        // Arrange
        val point1 = Point2D(1.0, 2.0)
        val point2 = Point2D(3.0, 4.0)

        // Act
        val digon = Digon(point1, point2)

        // Assert
        assertEquals(listOf(point1, point2), digon.points)
    }

    /** Verifies that a quadrilateral contains its four points. */
    @Test
    fun quadrilateral_ContainsPoints() {
        // Arrange
        val point1 = Point2D(1.0, 2.0)
        val point2 = Point2D(3.0, 4.0)
        val point3 = Point2D(5.0, 6.0)
        val point4 = Point2D(7.0, 8.0)

        // Act
        val quadrilateral = Quadrilateral(point1, point2, point3, point4)

        // Assert
        assertEquals(listOf(point1, point2, point3, point4), quadrilateral.points)
    }

    /** Verifies that a polygon joins its point strings. */
    @Test
    fun polygon_ToStringJoinsPoints() {
        // Arrange
        val polygon = object : Polygon(listOf(Point2D(1.0, 2.0), Point2D(3.0, 4.0))) {}

        // Act
        val result = polygon.toString()

        // Assert
        assertEquals("[1.0,2.0], [3.0,4.0]", result)
    }
}
