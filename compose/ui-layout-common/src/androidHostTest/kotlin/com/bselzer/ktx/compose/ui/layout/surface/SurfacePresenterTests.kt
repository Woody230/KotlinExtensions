package com.bselzer.ktx.compose.ui.layout.surface

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class SurfacePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that surface presenters merge explicit values while keeping existing ones. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = SurfacePresenter(
            shape = RectangleShape,
            color = Color.Red,
            contentColor = Color.Blue,
            border = BorderStroke(1.dp, Color.Black),
            elevation = 2.dp
        )
        val second = SurfacePresenter(
            shape = CircleShape,
            contentColor = Color.Yellow,
            border = BorderStroke(2.dp, Color.Magenta),
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.color)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(BorderStroke(2.dp, Color.Magenta), result.border)
        assertEquals(6.dp, result.elevation)
    }

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: SurfacePresenter? = null
        var expectedShape: Shape? = null
        var expectedColor: Color? = null
        var expectedContentColor: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SurfacePresenter().localized()
                expectedShape = MaterialTheme.shapes.medium
                expectedColor = MaterialTheme.colors.surface
                expectedContentColor = contentColorFor(MaterialTheme.colors.surface)
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedShape, result.shape)
        assertEquals(expectedColor, result.color)
        assertEquals(expectedContentColor, result.contentColor)
        assertNull(result.border)
        assertEquals(0.dp, result.elevation)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: SurfacePresenter? = null
        val border = BorderStroke(2.dp, Color.Black)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SurfacePresenter(
                    shape = CircleShape,
                    color = Color.Red,
                    contentColor = Color.Blue,
                    border = border,
                    elevation = 4.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.color)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(border, result.border)
        assertEquals(4.dp, result.elevation)
    }
}
