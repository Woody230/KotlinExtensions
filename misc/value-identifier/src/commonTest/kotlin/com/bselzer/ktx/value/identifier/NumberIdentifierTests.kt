package com.bselzer.ktx.value.identifier

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NumberIdentifierTests {
    /** Verifies that zero is considered the default value for numeric identifiers. */
    @Test
    fun isDefault_WithZero_ReturnsTrue() {
        // Act / Assert
        assertTrue(0.toByte().identifier().isDefault)
        assertTrue(0.toShort().identifier().isDefault)
        assertTrue(0.identifier().isDefault)
        assertTrue(0L.identifier().isDefault)
        assertTrue(0f.identifier().isDefault)
        assertTrue(0.0.identifier().isDefault)
    }

    /** Verifies that negative values are considered the default value for numeric identifiers. */
    @Test
    fun isDefault_WithNegativeValue_ReturnsTrue() {
        // Act / Assert
        assertTrue((-1).toByte().identifier().isDefault)
        assertTrue((-1).toShort().identifier().isDefault)
        assertTrue((-1).identifier().isDefault)
        assertTrue((-1L).identifier().isDefault)
        assertTrue((-1f).identifier().isDefault)
        assertTrue((-1.0).identifier().isDefault)
    }

    /** Verifies that positive values are not considered the default value for numeric identifiers. */
    @Test
    fun isDefault_WithPositiveValue_ReturnsFalse() {
        // Act / Assert
        assertFalse(1.toByte().identifier().isDefault)
        assertFalse(1.toShort().identifier().isDefault)
        assertFalse(1.identifier().isDefault)
        assertFalse(1L.identifier().isDefault)
        assertFalse(1f.identifier().isDefault)
        assertFalse(1.0.identifier().isDefault)
    }

    /** Verifies that byte identifiers compare against each numeric type. */
    @Test
    fun byteComparisons() {
        // Arrange
        val identifier = 5.toByte().identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5.toByte()) }
    }

    /** Verifies that short identifiers compare against each numeric type. */
    @Test
    fun shortComparisons() {
        // Arrange
        val identifier = 5.toShort().identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5.toShort()) }
    }

    /** Verifies that int identifiers compare against each numeric type. */
    @Test
    fun intComparisons() {
        // Arrange
        val identifier = 5.identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5) }
    }

    /** Verifies that long identifiers compare against each numeric type. */
    @Test
    fun longComparisons() {
        // Arrange
        val identifier = 5L.identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5L) }
    }

    /** Verifies that float identifiers compare against each numeric type. */
    @Test
    fun floatComparisons() {
        // Arrange
        val identifier = 5f.identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5f) }
    }

    /** Verifies that double identifiers compare against each numeric type. */
    @Test
    fun doubleComparisons() {
        // Arrange
        val identifier = 5.0.identifier()

        // Act / Assert
        assertNumberComparisons(identifier) { it.compareTo(5.0) }
    }

    /** Verifies that numeric identifiers compare against identifiers of the same value type. */
    @Test
    fun compareTo_OtherIdentifier_OrdersByValue() {
        // Act / Assert
        assertIdentifierOrdering(4.toByte().identifier(), 5.toByte().identifier())
        assertIdentifierOrdering(4.toShort().identifier(), 5.toShort().identifier())
        assertIdentifierOrdering(4.identifier(), 5.identifier())
        assertIdentifierOrdering(4L.identifier(), 5L.identifier())
        assertIdentifierOrdering(4f.identifier(), 5f.identifier())
        assertIdentifierOrdering(4.0.identifier(), 5.0.identifier())
    }
}

/**
 * Verifies that an identifier value of 5 compares correctly against the equal value and values below and above it for every numeric type.
 */
private fun <T : Number> assertNumberComparisons(identifier: NumberIdentifier<T>, compareToEqual: (NumberIdentifier<T>) -> Int) {
    assertEquals(0, compareToEqual(identifier))

    assertGreaterThanZero(identifier.compareTo(4.toByte()))
    assertGreaterThanZero(identifier.compareTo(4.toShort()))
    assertGreaterThanZero(identifier.compareTo(4))
    assertGreaterThanZero(identifier.compareTo(4L))
    assertGreaterThanZero(identifier.compareTo(4f))
    assertGreaterThanZero(identifier.compareTo(4.0))

    assertLessThanZero(identifier.compareTo(6.toByte()))
    assertLessThanZero(identifier.compareTo(6.toShort()))
    assertLessThanZero(identifier.compareTo(6))
    assertLessThanZero(identifier.compareTo(6L))
    assertLessThanZero(identifier.compareTo(6f))
    assertLessThanZero(identifier.compareTo(6.0))
}

/**
 * Verifies that the lower identifier compares less than and the higher identifier compares greater than the other.
 */
private fun <T> assertIdentifierOrdering(lower: Identifier<T>, higher: Identifier<T>) {
    assertTrue(lower < higher)
    assertTrue(higher > lower)
    assertEquals(0, lower.compareTo(lower))
}

private fun assertGreaterThanZero(value: Int) = assertTrue(value > 0)

private fun assertLessThanZero(value: Int) = assertTrue(value < 0)
