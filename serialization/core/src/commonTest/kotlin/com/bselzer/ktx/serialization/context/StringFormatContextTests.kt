package com.bselzer.ktx.serialization.context

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class StringFormatContextTests {
    private object JsonContext : StringFormatContext(Json.Default) {
        override fun <T> String.decode(deserializer: DeserializationStrategy<T>): T = instance.decodeFromString(deserializer, this)
    }

    /** Verifies that a literal string decodes using the configured format. */
    @Test
    fun decode_WithValidValue_ReturnsValue() {
        // Arrange
        val input = "\"Foo\""

        // Act
        val result = with(JsonContext) { input.decode<String>() }

        // Assert
        assertEquals("Foo", result)
    }

    /** Verifies that an invalid literal string throws on strict decode. */
    @Test
    fun decode_WithInvalidValue_Throws() {
        // Act / Assert
        assertFailsWith<SerializationException> {
            with(JsonContext) { "invalid".decode<String>() }
        }
    }

    /** Verifies that an invalid literal string decodes to null. */
    @Test
    fun decodeOrNull_WithInvalidValue_ReturnsNull() {
        // Act
        val result = with(JsonContext) { "invalid".decodeOrNull<String>() }

        // Assert
        assertNull(result)
    }

    /** Verifies that a valid literal string decodes to its value. */
    @Test
    fun decodeOrNull_WithValidValue_ReturnsValue() {
        // Act
        val result = with(JsonContext) { "\"Foo\"".decodeOrNull<String>() }

        // Assert
        assertEquals("Foo", result)
    }

    /** Verifies that a collection of literal strings decodes to values. */
    @Test
    fun decode_Collection_ReturnsValues() {
        // Arrange
        val input = listOf("\"Foo\"", "\"Bar\"")

        // Act
        val result = with(JsonContext) { input.decode<String>() }

        // Assert
        assertEquals(listOf("Foo", "Bar"), result)
    }

    /** Verifies that null and invalid values in a collection are omitted. */
    @Test
    fun decodeOrEmpty_Collection_OmitsInvalidValues() {
        // Arrange
        val input = listOf("\"Foo\"", null, "invalid", "\"Bar\"")

        // Act
        val result = with(JsonContext) { input.decodeOrEmpty<String>() }

        // Assert
        assertEquals(listOf("Foo", "Bar"), result)
    }

    /** Verifies that string map keys decode to typed keys. */
    @Test
    fun decodeKeys_WithValidKeys_ReturnsMap() {
        // Arrange
        val input = mapOf("\"a\"" to 1, "\"b\"" to 2)

        // Act
        val result = with(JsonContext) { input.decodeKeys<String, Int>() }

        // Assert
        assertEquals(mapOf("a" to 1, "b" to 2), result)
    }

    /** Verifies that invalid string map keys throw on strict decode. */
    @Test
    fun decodeKeys_WithInvalidKey_Throws() {
        // Arrange
        val input = mapOf("\"a\"" to 1, "invalid" to 2)

        // Act / Assert
        assertFailsWith<SerializationException> {
            with(JsonContext) { input.decodeKeys<String, Int>() }
        }
    }

    /** Verifies that invalid string map keys are omitted by the lenient key decode. */
    @Test
    fun decodeKeysOrEmpty_WithInvalidKey_OmitsEntry() {
        // Arrange
        val input = mapOf("\"a\"" to 1, "invalid" to 2)

        // Act
        val result = with(JsonContext) { input.decodeKeysOrEmpty<String, Int>() }

        // Assert
        assertEquals(mapOf("a" to 1), result)
    }

    /** Verifies that string map values decode to typed values. */
    @Test
    fun decodeValues_WithValidValues_ReturnsMap() {
        // Arrange
        val input = mapOf("a" to "1", "b" to "2")

        // Act
        val result = with(JsonContext) { input.decodeValues<String, Int>() }

        // Assert
        assertEquals(mapOf("a" to 1, "b" to 2), result)
    }

    /** Verifies that invalid string map values throw on strict decode. */
    @Test
    fun decodeValues_WithInvalidValue_Throws() {
        // Arrange
        val input = mapOf("a" to "1", "b" to "invalid")

        // Act / Assert
        assertFailsWith<SerializationException> {
            with(JsonContext) { input.decodeValues<String, Int>() }
        }
    }

    /** Verifies that invalid string map values are omitted by the lenient value decode. */
    @Test
    fun decodeValuesOrEmpty_WithInvalidValue_OmitsEntry() {
        // Arrange
        val input = mapOf("a" to "1", "b" to "invalid", "c" to "2")

        // Act
        val result = with(JsonContext) { input.decodeValuesOrEmpty<String, Int>() }

        // Assert
        assertEquals(mapOf("a" to 1, "c" to 2), result)
    }

    /** Verifies that explicit deserializers can be used for literal decode. */
    @Test
    fun decode_WithExplicitDeserializer_ReturnsValue() {
        // Arrange
        val input = "{\"value\":5}"
        val deserializer = TestModel.serializer()

        // Act
        val result = with(JsonContext) { input.decode(deserializer) }

        // Assert
        assertEquals(TestModel(5), result)
    }

    @Serializable
    private data class TestModel(val value: Int)
}
