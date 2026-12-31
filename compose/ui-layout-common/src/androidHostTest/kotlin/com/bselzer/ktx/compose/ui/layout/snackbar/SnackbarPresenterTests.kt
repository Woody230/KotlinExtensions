package com.bselzer.ktx.compose.ui.layout.snackbar

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.SnackbarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class SnackbarPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that snackbar presenters merge explicit fields while keeping existing values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = SnackbarPresenter(
            actionOnNewLine = TriState.TRUE,
            shape = RectangleShape,
            backgroundColor = Color.Red,
            contentColor = Color.Blue,
            actionColor = Color.Green,
            elevation = 2.dp
        )
        val second = SnackbarPresenter(
            shape = CircleShape,
            contentColor = Color.Yellow,
            actionColor = Color.Cyan,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(TriState.TRUE, result.actionOnNewLine)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(Color.Cyan, result.actionColor)
        assertEquals(6.dp, result.elevation)
    }

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: SnackbarPresenter? = null
        var expectedShape: Shape? = null
        var expectedBackground: Color? = null
        var expectedContentColor: Color? = null
        var expectedActionColor: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SnackbarPresenter().localized()
                expectedShape = MaterialTheme.shapes.small
                expectedBackground = SnackbarDefaults.backgroundColor
                expectedContentColor = MaterialTheme.colors.surface
                expectedActionColor = SnackbarDefaults.primaryActionColor
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.FALSE, result.actionOnNewLine)
        assertEquals(expectedShape, result.shape)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContentColor, result.contentColor)
        assertEquals(expectedActionColor, result.actionColor)
        assertEquals(6.dp, result.elevation)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: SnackbarPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SnackbarPresenter(
                    actionOnNewLine = TriState.TRUE,
                    shape = CircleShape,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    actionColor = Color.Green,
                    elevation = 2.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.TRUE, result.actionOnNewLine)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(Color.Green, result.actionColor)
        assertEquals(2.dp, result.elevation)
    }
}
