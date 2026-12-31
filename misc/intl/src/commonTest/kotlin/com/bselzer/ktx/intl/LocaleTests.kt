package com.bselzer.ktx.intl

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class LocaleTests {
    /** Verifies that the language tag is used for the string representation. */
    @Test
    fun toString_ReturnsLanguageTag() {
        // Arrange
        val locale = Locale("en-US")

        // Act
        val result = locale.toString()

        // Assert
        assertEquals("en-US", result)
    }

    /** Verifies that locales with the same language tag are equal and share a hash code. */
    @Test
    fun equalsAndHashCode_WithSameLanguageTag_AreEqual() {
        // Arrange
        val first = Locale("fr-CA")
        val second = Locale("fr-CA")

        // Act / Assert
        assertEquals(first, second)
        assertEquals(first.hashCode(), second.hashCode())
    }

    /** Verifies that locales with different language tags are not equal. */
    @Test
    fun equals_WithDifferentLanguageTag_AreNotEqual() {
        // Act / Assert
        assertNotEquals(Locale("en-US"), Locale("en-GB"))
        assertNotEquals<Any>(Locale("en-US"), "en-US")
    }

    /** Verifies that a locale is equal to itself. */
    @Test
    fun equals_WithSameInstance_IsEqual() {
        // Arrange
        val locale = Locale("en")

        // Act
        val result = locale == locale

        // Assert
        assertTrue(result)
    }
}
