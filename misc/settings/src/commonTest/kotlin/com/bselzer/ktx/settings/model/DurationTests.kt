@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.model

import com.bselzer.ktx.settings.FakeSuspendSettings
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.time.Duration.Companion.seconds

class DurationTests {
    /** Verifies that a missing duration resolves to the default value. */
    @Test
    fun getDuration_WhenMissing_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()

            // Act / Assert
            assertEquals(5.seconds, settings.getDuration(KEY, 5.seconds))
        }
    }

    /** Verifies that a missing duration resolves to null. */
    @Test
    fun getDurationOrNull_WhenMissing_ReturnsNull() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()

            // Act
            val value = settings.getDurationOrNull(KEY)

            // Assert
            assertNull(value)
        }
    }

    /** Verifies that a duration round trips through its ISO string representation. */
    @Test
    fun putDuration_RoundTripsIsoString() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val value = 5.seconds

            // Act
            settings.putDuration(KEY, value)

            // Assert
            assertEquals(value.toIsoString(), settings.getStringOrNull(KEY))
            assertEquals(value, settings.getDurationOrNull(KEY))
            assertEquals(value, settings.getDuration(KEY))
        }
    }

    /** Verifies that an invalid stored duration resolves to null or the default value. */
    @Test
    fun getDuration_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")

            // Act / Assert
            assertNull(settings.getDurationOrNull(KEY))
            assertEquals(5.seconds, settings.getDuration(KEY, 5.seconds))
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
