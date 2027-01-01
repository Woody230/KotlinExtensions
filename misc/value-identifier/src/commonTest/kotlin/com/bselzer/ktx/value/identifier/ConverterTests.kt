package com.bselzer.ktx.value.identifier

import kotlin.test.Test
import kotlin.test.assertEquals

class ConverterTests {
    /** Verifies that a byte converts to a byte identifier. */
    @Test
    fun byteIdentifier() {
        // Act
        val identifier = 5.toByte().identifier()

        // Assert
        assertEquals(5.toByte(), identifier.value)
        assertEquals("5", identifier.toString())
    }

    /** Verifies that a short converts to a short identifier. */
    @Test
    fun shortIdentifier() {
        // Act
        val identifier = 5.toShort().identifier()

        // Assert
        assertEquals(5.toShort(), identifier.value)
        assertEquals("5", identifier.toString())
    }

    /** Verifies that an int converts to an int identifier. */
    @Test
    fun intIdentifier() {
        // Act
        val identifier = 5.identifier()

        // Assert
        assertEquals(5, identifier.value)
        assertEquals("5", identifier.toString())
    }

    /** Verifies that a long converts to a long identifier. */
    @Test
    fun longIdentifier() {
        // Act
        val identifier = 5L.identifier()

        // Assert
        assertEquals(5L, identifier.value)
        assertEquals("5", identifier.toString())
    }

    /** Verifies that a float converts to a float identifier. */
    @Test
    fun floatIdentifier() {
        // Act
        val identifier = 5.5f.identifier()

        // Assert
        assertEquals(5.5f, identifier.value)
        assertEquals("5.5", identifier.toString())
    }

    /** Verifies that a double converts to a double identifier. */
    @Test
    fun doubleIdentifier() {
        // Act
        val identifier = 5.5.identifier()

        // Assert
        assertEquals(5.5, identifier.value)
        assertEquals("5.5", identifier.toString())
    }

    /** Verifies that a string converts to a string identifier. */
    @Test
    fun stringIdentifier() {
        // Act
        val identifier = "Foo".identifier()

        // Assert
        assertEquals("Foo", identifier.value)
        assertEquals("Foo", identifier.toString())
    }
}
