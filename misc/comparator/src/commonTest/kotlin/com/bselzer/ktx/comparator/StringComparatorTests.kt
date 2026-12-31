package com.bselzer.ktx.comparator

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class StringComparatorTests {
    /** Verifies that null values compare equal to each other. */
    @Test
    fun compare_WithBothNull_ReturnsZero() {
        // Arrange
        val comparator = StringComparator()

        // Act
        val result = comparator.compare(null, null)

        // Assert
        assertEquals(0, result)
    }

    /** Verifies that null sorts before a non-null value in ascending order. */
    @Test
    fun compare_WithNullFirstInAscendingOrder_ReturnsNegative() {
        // Arrange
        val comparator = StringComparator()

        // Act
        val result = comparator.compare(null, "Foo")

        // Assert
        assertTrue(result < 0)
    }

    /** Verifies that a non-null value sorts after null in ascending order. */
    @Test
    fun compare_WithNullSecondInAscendingOrder_ReturnsPositive() {
        // Arrange
        val comparator = StringComparator()

        // Act
        val result = comparator.compare("Foo", null)

        // Assert
        assertTrue(result > 0)
    }

    /** Verifies that non-null strings compare in ascending order by default. */
    @Test
    fun compare_WithAscendingOrder_ComparesNaturally() {
        // Arrange
        val comparator = StringComparator()

        // Act / Assert
        assertTrue(comparator.compare("Bar", "Foo") < 0)
        assertTrue(comparator.compare("Foo", "Bar") > 0)
        assertEquals(0, comparator.compare("Foo", "Foo"))
    }

    /** Verifies that non-null strings compare in descending order when configured. */
    @Test
    fun compare_WithDescendingOrder_ReversesComparison() {
        // Arrange
        val comparator = StringComparator(ascending = false)

        // Act / Assert
        assertTrue(comparator.compare("Bar", "Foo") > 0)
        assertTrue(comparator.compare("Foo", "Bar") < 0)
        assertEquals(0, comparator.compare("Foo", "Foo"))
    }

    /** Verifies that null still sorts before a non-null value in descending order. */
    @Test
    fun compare_WithNullInDescendingOrder_ReturnsNegative() {
        // Arrange
        val comparator = StringComparator(ascending = false)

        // Act
        val result = comparator.compare(null, "Foo")

        // Assert
        assertTrue(result < 0)
    }
}
