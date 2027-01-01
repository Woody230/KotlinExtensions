package com.bselzer.ktx.compose.ui.layout.merge

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ComponentMergerTests {
    /** Verifies that only the default value is detected as default. */
    @Test
    fun isDefault_WithDefaultAndExplicitValues() {
        // Arrange
        val merger = IntMerger()

        // Act / Assert
        assertTrue(merger.isDefault(merger.default))
        assertFalse(merger.isDefault(1))
    }

    /** Verifies that an explicit second value wins over the first value. */
    @Test
    fun safeMerge_WithExplicitSecond_ReturnsSecond() {
        // Arrange
        val merger = IntMerger()

        // Act
        val result = merger.safeMerge(1, 2)

        // Assert
        assertEquals(2, result)
    }

    /** Verifies that a default second value preserves the first value. */
    @Test
    fun safeMerge_WithDefaultSecond_ReturnsFirst() {
        // Arrange
        val merger = IntMerger()

        // Act
        val result = merger.safeMerge(1, merger.default)

        // Assert
        assertEquals(1, result)
    }

    /** Verifies that an explicit second value wins when the first value is default. */
    @Test
    fun safeMerge_WithDefaultFirst_ReturnsSecond() {
        // Arrange
        val merger = IntMerger()

        // Act
        val result = merger.safeMerge(merger.default, 2)

        // Assert
        assertEquals(2, result)
    }

    /** Verifies that both default values resolve to the default value. */
    @Test
    fun safeMerge_WithBothDefault_ReturnsDefault() {
        // Arrange
        val merger = IntMerger()

        // Act
        val result = merger.safeMerge(merger.default, merger.default)

        // Assert
        assertEquals(merger.default, result)
    }

    /** Verifies that null merging prefers a non-null value and handles missing values. */
    @Test
    fun nullMerge_WithNullAndExplicitValues() {
        // Arrange
        val merger = IntMerger()

        // Act / Assert
        assertNull(merger.nullMerge(1, null))
        assertEquals(2, merger.nullMerge(null, 2))
        assertEquals(2, merger.nullMerge(1, 2))
        assertNull(merger.nullMerge(null, null))
        assertEquals(1, merger.nullMerge(1, merger.default))
    }

    /** Verifies the default values of the simple primitive mergers. */
    @Test
    fun primitiveMergers_HaveExpectedDefaults() {
        // Act / Assert
        assertEquals(Int.MIN_VALUE + 1, IntMerger().default)
        assertTrue(FloatMerger().default.isNaN())
        assertEquals(Color.Unspecified, ColorMerger().default)
        assertEquals(Dp.Unspecified, DpMerger().default)
        assertEquals(TextUnit.Unspecified, TextUnitMerger().default)
        assertEquals(TriState.DEFAULT, TriStateMerger().default)
        assertNull(RoleMerger().default)
    }

    /** Verifies that the nullable role merger merges explicit roles. */
    @Test
    fun roleMerger_MergesNullableValues() {
        // Arrange
        val merger = RoleMerger()

        // Act / Assert
        assertEquals(Role.Button, merger.nullMerge(Role.Button, null))
        assertEquals(Role.Button, merger.nullMerge(null, Role.Button))
        assertEquals(Role.Button, merger.nullMerge(Role.Button, Role.Button))
        assertNull(merger.nullMerge(null, null))
    }
}
