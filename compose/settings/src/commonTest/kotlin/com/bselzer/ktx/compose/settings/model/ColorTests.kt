@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.compose.settings.model

import androidx.compose.ui.graphics.Color
import com.bselzer.ktx.compose.settings.FakeSuspendSettings
import com.bselzer.ktx.compose.ui.graphics.color.hex
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ColorTests {
    /** Verifies that a missing color resolves to the default value. */
    @Test
    fun getColor_WhenMissing_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()

            // Act
            val color = settings.getColor(KEY, Color.Red)

            // Assert
            assertEquals(Color.Red, color)
        }
    }

    /** Verifies that a missing color resolves to null. */
    @Test
    fun getColorOrNull_WhenMissing_ReturnsNull() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()

            // Act
            val color = settings.getColorOrNull(KEY)

            // Assert
            assertNull(color)
        }
    }

    /** Verifies that a color round trips through its hex string representation. */
    @Test
    fun putColor_RoundTripsHexString() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val color = Color.Red

            // Act
            settings.putColor(KEY, color)

            // Assert
            assertEquals(color.hex().value, settings.getStringOrNull(KEY))
            assertEquals(color, settings.getColorOrNull(KEY))
            assertEquals(color, settings.getColor(KEY))
        }
    }

    /** Verifies that an invalid stored color resolves to null or the default value. */
    @Test
    fun getColor_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")

            // Act / Assert
            assertNull(settings.getColorOrNull(KEY))
            assertEquals(Color.Red, settings.getColor(KEY, Color.Red))
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
