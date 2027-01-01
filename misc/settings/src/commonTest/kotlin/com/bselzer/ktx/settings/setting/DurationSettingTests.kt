@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.setting

import com.bselzer.ktx.settings.FakeSuspendSettings
import com.bselzer.ktx.settings.assertSettingRoundTrip
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit

class DurationSettingTests {
    /** Verifies that a duration setting reads, writes, and removes its value. */
    @Test
    fun durationSetting() {
        runTest {
            // Arrange
            val setting = DurationSetting(FakeSuspendSettings(), KEY, 1.seconds)

            // Act / Assert
            assertSettingRoundTrip(setting, 1.seconds, 5.seconds)
        }
    }

    /** Verifies that a duration setting persists the ISO string representation. */
    @Test
    fun durationSetting_StoresIsoString() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val setting = DurationSetting(settings, KEY)
            val value = 5.seconds

            // Act
            setting.set(value)

            // Assert
            assertEquals(value.toIsoString(), settings.getStringOrNull(KEY))
        }
    }

    /** Verifies that an invalid stored duration resolves to the default value. */
    @Test
    fun durationSetting_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")
            val setting = DurationSetting(settings, KEY, 1.seconds)

            // Act / Assert
            assertEquals(1.seconds, setting.get())
            assertNull(setting.getOrNull())
        }
    }

    /** Verifies that an initial duration setting exposes and delegates its initial amount and unit. */
    @Test
    fun initialDurationSetting() {
        runTest {
            // Arrange
            val setting = InitialDurationSetting(FakeSuspendSettings(), KEY, initialAmount = 5, initialUnit = DurationUnit.SECONDS)

            // Act / Assert
            assertEquals(KEY, setting.key)
            assertEquals(5, setting.initialAmount)
            assertEquals(DurationUnit.SECONDS, setting.initialUnit)
            assertEquals(5.seconds, setting.defaultValue)
            assertSettingRoundTrip(setting, 5.seconds, 10.seconds)
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
