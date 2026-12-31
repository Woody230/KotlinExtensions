package com.bselzer.ktx.geometry.serialization

import com.bselzer.ktx.geometry.dimension.bi.Dimension2D
import com.bselzer.ktx.geometry.dimension.bi.polygon.Digon
import com.bselzer.ktx.geometry.dimension.bi.polygon.Quadrilateral
import com.bselzer.ktx.geometry.dimension.bi.position.Point2D
import com.bselzer.ktx.geometry.dimension.tri.position.Point3D
import com.bselzer.ktx.serialization.serializer.GeometryModules
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class GeometrySerializationRoundTripTests {
    private val json2D = Json { serializersModule = GeometryModules.TWO_DIMENSIONAL }
    private val json3D = Json { serializersModule = GeometryModules.THREE_DIMENSIONAL }

    /** Verifies that a point round trips as an array. */
    @Test
    fun point2D_RoundTrip() {
        // Arrange
        val point = Point2D(1.5, 2.5)

        // Act
        val encoded = json2D.encodeToString(point)
        val decoded = json2D.decodeFromString<Point2D>(encoded)

        // Assert
        assertEquals("[1.5,2.5]", encoded)
        assertEquals(point, decoded)
    }

    /** Verifies that a 2D dimension round trips as an array. */
    @Test
    fun dimension2D_RoundTrip() {
        // Arrange
        val dimension = Dimension2D(10.0, 20.0)

        // Act
        val decoded = json2D.decodeFromString<Dimension2D>(json2D.encodeToString(dimension))

        // Assert
        assertEquals(dimension, decoded)
    }

    /** Verifies that a digon round trips as an array of points. */
    @Test
    fun digon_RoundTrip() {
        // Arrange
        val digon = Digon(Point2D(1.0, 2.0), Point2D(3.0, 4.0))

        // Act
        val decoded = json2D.decodeFromString<Digon>(json2D.encodeToString(digon))

        // Assert
        assertEquals(digon, decoded)
    }

    /** Verifies that a quadrilateral round trips as an array of points. */
    @Test
    fun quadrilateral_RoundTrip() {
        // Arrange
        val quadrilateral = Quadrilateral(
            Point2D(1.0, 2.0),
            Point2D(3.0, 4.0),
            Point2D(5.0, 6.0),
            Point2D(7.0, 8.0)
        )

        // Act
        val decoded = json2D.decodeFromString<Quadrilateral>(json2D.encodeToString(quadrilateral))

        // Assert
        assertEquals(quadrilateral, decoded)
    }

    /** Verifies that a 3D point round trips as an array. */
    @Test
    fun point3D_RoundTrip() {
        // Arrange
        val point = Point3D(1.5, 2.5, 3.5)

        // Act
        val decoded = json3D.decodeFromString<Point3D>(json3D.encodeToString(point))

        // Assert
        assertEquals(point, decoded)
    }
}
