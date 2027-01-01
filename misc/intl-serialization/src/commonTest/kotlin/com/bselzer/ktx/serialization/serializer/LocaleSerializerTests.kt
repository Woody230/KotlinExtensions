package com.bselzer.ktx.serialization.serializer

import com.bselzer.ktx.intl.Locale
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class LocaleSerializerTests {
    private val serializer = LocaleSerializer()

    /** Verifies that a locale serializes to its language tag. */
    @Test
    fun serialize_EncodesLanguageTag() {
        // Arrange
        val locale = Locale("fr-CA")

        // Act
        val output = Json.encodeToString(serializer, locale)

        // Assert
        assertEquals("\"fr-CA\"", output)
    }

    /** Verifies that a language tag deserializes to a locale. */
    @Test
    fun deserialize_DecodesLocale() {
        // Arrange
        val input = "\"en-US\""

        // Act
        val locale = Json.decodeFromString(serializer, input)

        // Assert
        assertEquals(Locale("en-US"), locale)
    }

    /** Verifies that the serializer uses a string descriptor. */
    @Test
    fun descriptor_HasStringKind() {
        // Act / Assert
        assertEquals(PrimitiveKind.STRING, serializer.descriptor.kind)
    }

    /** Verifies that an empty locale round trips. */
    @Test
    fun serialize_WithEmptyLocale_RoundTrips() {
        // Arrange
        val locale = Locale("")

        // Act
        val output = Json.encodeToString(serializer, locale)
        val decoded = Json.decodeFromString(serializer, output)

        // Assert
        assertEquals("\"\"", output)
        assertEquals(locale, decoded)
    }
}
