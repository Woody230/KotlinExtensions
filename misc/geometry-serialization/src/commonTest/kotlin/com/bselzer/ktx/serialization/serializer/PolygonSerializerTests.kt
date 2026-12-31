package com.bselzer.ktx.serialization.serializer

import com.bselzer.ktx.geometry.dimension.bi.polygon.Polygon
import com.bselzer.ktx.geometry.dimension.bi.position.Point2D
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class PolygonSerializerTests {
    /** Verifies that polygon points round trip through JSON arrays. */
    @Test
    fun roundTrip() {
        // Arrange
        val serializer = TestPolygonSerializer()
        val polygon = TestPolygon(listOf(Point2D(1.0, 2.0), Point2D(3.0, 4.0)))

        // Act
        val encoded = Json.encodeToString(serializer, polygon)
        val decoded = Json.decodeFromString(serializer, encoded)

        // Assert
        assertEquals("[[1.0,2.0],[3.0,4.0]]", encoded)
        assertEquals(polygon.points, decoded.points)
        assertEquals("TestPolygon", serializer.descriptor.serialName)
    }

    /** Verifies that missing point components default to zero. */
    @Test
    fun deserializeComponents_WithMissingComponents_UsesZeros() {
        // Arrange
        val serializer = TestPolygonSerializer()

        // Act
        val polygon = serializer.deserialize(listOf(listOf(1.0, 2.0), listOf(3.0), emptyList()))

        // Assert
        assertEquals(
            listOf(Point2D(1.0, 2.0), Point2D(3.0, 0.0), Point2D(0.0, 0.0)),
            polygon.points
        )
    }

    /** Verifies that missing points default to the origin when accessed by index. */
    @Test
    fun deserialize_WithMissingPoints_UsesDefaultPoint() {
        // Arrange
        val serializer = TwoPointPolygonSerializer()

        // Act
        val polygon = serializer.deserialize(listOf(listOf(1.0, 2.0)))

        // Assert
        assertEquals(Point2D(1.0, 2.0), polygon.points[0])
        assertEquals(Point2D(), polygon.points[1])
    }

    private class TestPolygon(points: List<Point2D>) : Polygon(points)

    private class TestPolygonSerializer : PolygonSerializer<TestPolygon>() {
        override val serialName: String = "TestPolygon"

        override fun deserialize(points: List<Point2D>): TestPolygon = TestPolygon(points)
    }

    private class TwoPointPolygonSerializer : PolygonSerializer<TestPolygon>() {
        override val serialName: String = "TestPolygon"

        override fun deserialize(points: List<Point2D>): TestPolygon = TestPolygon(
            listOf(points.at(0), points.at(1))
        )
    }
}
