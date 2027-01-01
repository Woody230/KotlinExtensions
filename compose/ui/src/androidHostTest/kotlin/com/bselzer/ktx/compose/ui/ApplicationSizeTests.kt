package com.bselzer.ktx.compose.ui

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.DpSize
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class ApplicationSizeTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the application size reports its current and minimum dimensions. */
    @Test
    fun applicationSize_ReportsDimensions() {
        // Arrange
        var current: DpSize? = null
        var minimum: DpSize? = null

        // Act
        rule.setContent {
            current = ApplicationSize.current
            minimum = ApplicationSize.minimum
        }
        rule.waitForIdle()

        // Assert
        val currentSize = current
        val minimumSize = minimum
        assertTrue(currentSize != null && currentSize.width.value > 0f)
        assertTrue(currentSize != null && currentSize.height.value > 0f)
        assertTrue(minimumSize != null && minimumSize.width.value > 0f)
        assertEquals(0f, minimumSize?.height?.value)
    }
}
