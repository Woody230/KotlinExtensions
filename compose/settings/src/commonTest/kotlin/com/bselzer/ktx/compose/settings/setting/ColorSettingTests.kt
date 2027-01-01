@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.compose.settings.setting

import androidx.compose.ui.graphics.Color
import com.bselzer.ktx.compose.settings.FakeSuspendSettings
import com.bselzer.ktx.compose.ui.graphics.color.hex
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ColorSettingTests {
    /** Verifies that a color setting reads, writes, and removes its value. */
    @Test
    fun colorSetting_RoundTrips() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val setting = ColorSetting(settings, KEY, Color.Black)

            // Act / Assert
            assertEquals(Color.Black, setting.get())
            assertNull(setting.getOrNull())

            setting.set(Color.Red)
            assertEquals(Color.Red, setting.get())
            assertEquals(Color.Red, setting.getOrNull())
            assertEquals(Color.Red.hex().value, settings.getStringOrNull(KEY))

            setting.remove()
            assertEquals(Color.Black, setting.get())
            assertNull(setting.getOrNull())
        }
    }

    /** Verifies that an invalid stored value resolves to the default value. */
    @Test
    fun colorSetting_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")
            val setting = ColorSetting(settings, KEY, Color.Blue)

            // Act / Assert
            assertEquals(Color.Blue, setting.get())
            assertNull(setting.getOrNull())
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
