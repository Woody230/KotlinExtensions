package com.bselzer.ktx.value.identifier

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class StringIdentifierTests {
    /** Verifies that empty and whitespace-only strings are considered the default value. */
    @Test
    fun isDefault_WithBlankValue_ReturnsTrue() {
        // Act / Assert
        assertTrue("".identifier().isDefault)
        assertTrue("   ".identifier().isDefault)
    }

    /** Verifies that non-blank strings are not considered the default value. */
    @Test
    fun isDefault_WithNonBlankValue_ReturnsFalse() {
        // Act / Assert
        assertFalse("Foo".identifier().isDefault)
    }

    /** Verifies that string identifiers compare against strings. */
    @Test
    fun compareTo_String() {
        // Arrange
        val identifier = "Foo".identifier()

        // Act / Assert
        assertTrue(identifier.compareTo("Bar") > 0)
        assertEquals(0, identifier.compareTo("Foo"))
        assertTrue(identifier.compareTo("Goo") < 0)
    }

    /** Verifies that string identifiers compare against other string identifiers. */
    @Test
    fun compareTo_Identifier() {
        // Arrange
        val lower = "Bar".identifier()
        val higher = "Foo".identifier()

        // Act / Assert
        assertTrue(lower < higher)
        assertTrue(higher > lower)
        assertEquals(0, lower.compareTo("Bar".identifier()))
    }
}
