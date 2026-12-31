package com.bselzer.ktx.compose.ui.layout.floatingactionbutton

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class FloatingActionButtonPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized floating action button uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: FloatingActionButtonPresenter? = null
        var expectedShape: Shape? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = FloatingActionButtonPresenter().localized()
                expectedShape = MaterialTheme.shapes.small.copy(CornerSize(percent = 50))
                expectedBackground = MaterialTheme.colors.secondary
                expectedContent = contentColorFor(MaterialTheme.colors.secondary)
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedShape, result.shape)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
    }

    /** Verifies that explicit floating action button fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: FloatingActionButtonPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = FloatingActionButtonPresenter(
                    shape = CircleShape,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }
}
