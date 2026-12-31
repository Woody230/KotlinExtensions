package com.bselzer.ktx.datetime.timer

import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant

class CountdownTests {
    /** Verifies that a countdown emits the remaining time until it reaches zero. */
    @Test
    fun countdown_EmitsRemainingTimeUntilZero() {
        runTest {
            // Arrange
            val start = Instant.parse("2026-01-01T00:00:00Z")
            var elapsed = Duration.ZERO
            val clock = object : Clock {
                override fun now(): Instant = start + elapsed
            }
            val values = mutableListOf<Duration>()
            val job = launch { clock.countdown(start, 3.seconds, 1.seconds).toList(values) }
            testScheduler.runCurrent()

            // Act
            repeat(3) {
                testScheduler.advanceTimeBy(1.seconds)
                elapsed += 1.seconds
                testScheduler.runCurrent()
            }
            job.join()

            // Assert
            assertEquals(listOf(3.seconds, 2.seconds, 1.seconds, Duration.ZERO), values)
        }
    }

    /** Verifies that a countdown with an elapsed start time emits zero. */
    @Test
    fun countdown_AlreadyExpired_EmitsZero() {
        runTest {
            // Arrange
            val start = Instant.parse("2026-01-01T00:00:00Z")
            val clock = object : Clock {
                override fun now(): Instant = start + 5.seconds
            }

            // Act
            val values = clock.countdown(start, 3.seconds, 1.seconds).toList()

            // Assert
            assertEquals(listOf(Duration.ZERO), values)
        }
    }
}
