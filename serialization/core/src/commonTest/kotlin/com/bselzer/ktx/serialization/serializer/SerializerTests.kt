package com.bselzer.ktx.serialization.serializer

import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SerializerTests {
    /** Verifies that integers serialize as numbers. */
    @Test
    fun integerSerializer_SerializesInt() {
        // Arrange
        val serializer = IntegerSerializer()

        // Act
        val output = Json.encodeToString(serializer, 5)

        // Assert
        assertEquals("5", output)
    }

    /** Verifies that numeric strings deserialize as integers. */
    @Test
    fun integerSerializer_DeserializesNumericString() {
        // Arrange
        val serializer = IntegerSerializer()

        // Act
        val value = Json.decodeFromString(serializer, "\"5\"")

        // Assert
        assertEquals(5, value)
    }

    /** Verifies that boolean strings deserialize as one and zero. */
    @Test
    fun integerSerializer_DeserializesBooleanStrings() {
        // Arrange
        val serializer = IntegerSerializer()

        // Act / Assert
        assertEquals(1, Json.decodeFromString(serializer, "\"true\""))
        assertEquals(0, Json.decodeFromString(serializer, "\"false\""))
        assertEquals(1, Json.decodeFromString(serializer, "\"TRUE\""))
        assertEquals(0, Json.decodeFromString(serializer, "\"False\""))
    }

    /** Verifies that non-numeric strings fail to deserialize as integers. */
    @Test
    fun integerSerializer_WithInvalidString_Throws() {
        // Arrange
        val serializer = IntegerSerializer()

        // Act / Assert
        assertFailsWith<NumberFormatException> {
            Json.decodeFromString(serializer, "\"invalid\"")
        }
    }

    /** Verifies that a regex serializes to its pattern. */
    @Test
    fun regexPatternSerializer_SerializesPattern() {
        // Arrange
        val serializer = RegexPatternSerializer()
        val pattern = "^Foo\\s+Bar$"

        // Act
        val output = Json.encodeToString(serializer, Regex(pattern))

        // Assert
        assertEquals("\"^Foo\\\\s+Bar$\"", output)
    }

    /** Verifies that a regex pattern deserializes to a regex. */
    @Test
    fun regexPatternSerializer_DeserializesPattern() {
        // Arrange
        val serializer = RegexPatternSerializer()

        // Act
        val regex = Json.decodeFromString(serializer, "\"^Foo.*\"")

        // Assert
        assertEquals("^Foo.*", regex.pattern)
    }

    /** Verifies that the regex serializer uses a string descriptor. */
    @Test
    fun regexPatternSerializer_HasStringDescriptor() {
        // Arrange
        val serializer = RegexPatternSerializer()

        // Act / Assert
        assertEquals(PrimitiveKind.STRING, serializer.descriptor.kind)
    }

    /** Verifies that a map serializes as an array of arrays. */
    @Test
    fun mapArraySerializer_SerializesMap() {
        // Arrange
        val serializer = MapArraySerializer(Int.serializer(), Int.serializer())

        // Act
        val output = Json.encodeToString(serializer, mapOf(1 to 2, 3 to 4))

        // Assert
        assertEquals("[[1,2],[3,4]]", output)
    }

    /** Verifies that an array of arrays deserializes to a map. */
    @Test
    fun mapArraySerializer_DeserializesMap() {
        // Arrange
        val serializer = MapArraySerializer(Int.serializer(), Int.serializer())

        // Act
        val map = Json.decodeFromString(serializer, "[[1,2],[3,4]]")

        // Assert
        assertEquals(mapOf(1 to 2, 3 to 4), map)
    }

    /** Verifies that an empty array deserializes to an empty map. */
    @Test
    fun mapArraySerializer_DeserializesEmptyMap() {
        // Arrange
        val serializer = MapArraySerializer(Int.serializer(), Int.serializer())

        // Act
        val map = Json.decodeFromString(serializer, "[]")

        // Assert
        assertEquals(emptyMap(), map)
    }
}
