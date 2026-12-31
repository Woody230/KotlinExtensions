package com.bselzer.ktx.serialization.serializer

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

class DurationSerializerTests {
    /** Verifies that the lenient duration serializer encodes an ISO string. */
    @Test
    fun lenientDuration_SerializesIsoString() {
        // Arrange
        val serializer = LenientDurationSerializer()
        val duration = 5.hours + 15.minutes

        // Act
        val output = Json.encodeToString(serializer, duration)

        // Assert
        assertEquals("\"${duration.toIsoString()}\"", output)
        assertEquals(PrimitiveKind.STRING, serializer.descriptor.kind)
    }

    /** Verifies that the lenient duration serializer decodes lenient duration strings. */
    @Test
    fun lenientDuration_DeserializesLenientString() {
        // Arrange
        val serializer = LenientDurationSerializer()

        // Act
        val duration = Json.decodeFromString(serializer, "\"5h 15m\"")

        // Assert
        assertEquals(5.hours + 15.minutes, duration)
    }

    /** Verifies that the lenient duration serializer fails on invalid input. */
    @Test
    fun lenientDuration_WithInvalidString_Throws() {
        // Arrange
        val serializer = LenientDurationSerializer()

        // Act / Assert
        assertFailsWith<IllegalArgumentException> {
            Json.decodeFromString(serializer, "\"invalid\"")
        }
    }

    /** Verifies that the millisecond duration serializer round trips a duration. */
    @Test
    fun millisecondDuration_RoundTrips() {
        // Arrange
        val serializer = MillisecondDurationSerializer()
        val duration = 1500.milliseconds

        // Act
        val output = Json.encodeToString(serializer, duration)
        val decoded = Json.decodeFromString(serializer, output)

        // Assert
        assertEquals("1500.0", output)
        assertEquals(duration, decoded)
        assertEquals(PrimitiveKind.DOUBLE, serializer.descriptor.kind)
    }

    /** Verifies that the second duration serializer round trips a duration. */
    @Test
    fun secondDuration_RoundTrips() {
        // Arrange
        val serializer = SecondDurationSerializer()
        val duration = 90.seconds

        // Act
        val output = Json.encodeToString(serializer, duration)
        val decoded = Json.decodeFromString(serializer, output)

        // Assert
        assertEquals("90.0", output)
        assertEquals(duration, decoded)
        assertEquals(PrimitiveKind.DOUBLE, serializer.descriptor.kind)
    }

    /** Verifies that fractional values survive second serialization. */
    @Test
    fun secondDuration_WithFraction_Deserializes() {
        // Arrange
        val serializer = SecondDurationSerializer()

        // Act
        val duration = Json.decodeFromString<Duration>(serializer, "1.5")

        // Assert
        assertEquals(1500.milliseconds, duration)
    }
}
