package com.bselzer.ktx.datetime.format

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit

class DurationBoundTests {
    /** Verifies that the default range covers all positive days. */
    @Test
    fun minRange_WithDefaultBounds() {
        // Arrange
        val bound = DurationBound()

        // Act
        val range = bound.minRange(DurationUnit.DAYS)

        // Assert
        assertEquals(1..Int.MAX_VALUE, range)
    }

    /** Verifies that the range converts both bounds to the requested unit. */
    @Test
    fun minRange_ConvertsBounds() {
        // Arrange
        val bound = DurationBound(min = 1.days, max = 10.days)

        // Act / Assert
        assertEquals(1..10, bound.minRange(DurationUnit.DAYS))
        assertEquals(24..240, bound.minRange(DurationUnit.HOURS))
        assertEquals(1440..14400, bound.minRange(DurationUnit.MINUTES))
    }

    /** Verifies that a minimum bound that converts to zero is clamped to one. */
    @Test
    fun minRange_WithSmallMinimum_ClampsToOne() {
        // Arrange
        val bound = DurationBound(min = 30.seconds, max = 2.minutes)

        // Act
        val range = bound.minRange(DurationUnit.MINUTES)

        // Assert
        assertEquals(1..2, range)
    }

    /** Verifies that binding clamps amounts to the range. */
    @Test
    fun minBind_ClampsAmount() {
        // Arrange
        val bound = DurationBound(min = 30.seconds, max = 2.minutes)

        // Act / Assert
        assertEquals(1, bound.minBind(0, DurationUnit.MINUTES))
        assertEquals(1, bound.minBind(1, DurationUnit.MINUTES))
        assertEquals(2, bound.minBind(2, DurationUnit.MINUTES))
        assertEquals(2, bound.minBind(5, DurationUnit.MINUTES))
    }

    /** Verifies that a wider bound clamps using converted values. */
    @Test
    fun minBind_WithHours() {
        // Arrange
        val bound = DurationBound(min = 1.hours, max = 4.hours)

        // Act / Assert
        assertEquals(60, bound.minBind(0, DurationUnit.MINUTES))
        assertEquals(120, bound.minBind(120, DurationUnit.MINUTES))
        assertEquals(240, bound.minBind(1000, DurationUnit.MINUTES))
    }
}
