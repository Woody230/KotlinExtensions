package com.bselzer.ktx.comparator.userfriendly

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

    /** Verifies that null sorts before a non-null value. */
    @Test
    fun compare_WithNullFirst_ReturnsNegative() {
        // Arrange
        val comparator = StringComparator()

        // Act
        val result = comparator.compare(null, "foo_bar")

        // Assert
        assertTrue(result < 0)
    }

    /** Verifies that strings compare by their user friendly representations. */
    @Test
    fun compare_ComparesUserFriendlyNames() {
        // Arrange
        val comparator = StringComparator()

        // Act / Assert
        assertTrue(comparator.compare("foo_alpha", "foo_beta") < 0)
        assertTrue(comparator.compare("foo_beta", "foo_alpha") > 0)
        assertEquals(0, comparator.compare("foo_bar", "FOO_BAR"))
    }
}
