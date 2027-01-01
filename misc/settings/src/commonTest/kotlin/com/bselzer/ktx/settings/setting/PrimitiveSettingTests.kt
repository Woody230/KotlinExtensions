@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.setting

import com.bselzer.ktx.settings.FakeSuspendSettings
import com.bselzer.ktx.settings.assertSettingRoundTrip
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class PrimitiveSettingTests {
    /** Verifies that a boolean setting reads, writes, and removes its value. */
    @Test
    fun booleanSetting() {
        runTest {
            // Arrange
            val setting = BooleanSetting(FakeSuspendSettings(), KEY, true)

            // Act / Assert
            assertSettingRoundTrip(setting, true, false)
        }
    }

    /** Verifies that an int setting reads, writes, and removes its value. */
    @Test
    fun intSetting() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, 1)

            // Act / Assert
            assertSettingRoundTrip(setting, 1, 2)
        }
    }

    /** Verifies that a long setting reads, writes, and removes its value. */
    @Test
    fun longSetting() {
        runTest {
            // Arrange
            val setting = LongSetting(FakeSuspendSettings(), KEY, 1L)

            // Act / Assert
            assertSettingRoundTrip(setting, 1L, 2L)
        }
    }

    /** Verifies that a float setting reads, writes, and removes its value. */
    @Test
    fun floatSetting() {
        runTest {
            // Arrange
            val setting = FloatSetting(FakeSuspendSettings(), KEY, 1f)

            // Act / Assert
            assertSettingRoundTrip(setting, 1f, 2f)
        }
    }

    /** Verifies that a double setting reads, writes, and removes its value. */
    @Test
    fun doubleSetting() {
        runTest {
            // Arrange
            val setting = DoubleSetting(FakeSuspendSettings(), KEY, 1.0)

            // Act / Assert
            assertSettingRoundTrip(setting, 1.0, 2.0)
        }
    }

    /** Verifies that a string setting reads, writes, and removes its value. */
    @Test
    fun stringSetting() {
        runTest {
            // Arrange
            val setting = StringSetting(FakeSuspendSettings(), KEY, "Foo")

            // Act / Assert
            assertSettingRoundTrip(setting, "Foo", "Bar")
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
