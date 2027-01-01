package com.bselzer.ktx.compose.ui.layout.divider

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.LayoutOrientation
import com.bselzer.ktx.compose.ui.layout.LocalLayoutOrientation
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DividerPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that divider presenters merge explicit fields. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = DividerPresenter(
            color = Color.Red,
            thickness = 2.dp,
            startIndent = 1.dp,
            orientation = LayoutOrientation.VERTICAL
        )
        val second = DividerPresenter(
            thickness = 4.dp,
            startIndent = 3.dp,
            orientation = LayoutOrientation.HORIZONTAL
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Red, result.color)
        assertEquals(4.dp, result.thickness)
        assertEquals(3.dp, result.startIndent)
        assertEquals(LayoutOrientation.HORIZONTAL, result.orientation)
    }

    /** Verifies that the localized divider defaults to a horizontal divider with theme color. */
    @Test
    fun localized_WithDefaultOrientation_UsesHorizontalAndThemeColor() {
        // Arrange
        var localized: DividerPresenter? = null
        var expectedColor: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedColor = MaterialTheme.colors.onSurface.copy(alpha = 0.12f)
                localized = DividerPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedColor, result.color)
        assertEquals(1.dp, result.thickness)
        assertEquals(0.dp, result.startIndent)
        assertEquals(LayoutOrientation.HORIZONTAL, result.orientation)
    }

    /** Verifies that a divider in a vertical layout is oriented horizontally. */
    @Test
    fun localized_InVerticalLayout_UsesHorizontalOrientation() {
        // Arrange
        var localized: DividerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalLayoutOrientation provides LayoutOrientation.VERTICAL) {
                    localized = DividerPresenter().localized()
                }
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(LayoutOrientation.HORIZONTAL, assertNotNull(localized).orientation)
    }

    /** Verifies that a divider in a horizontal layout is oriented vertically. */
    @Test
    fun localized_InHorizontalLayout_UsesVerticalOrientation() {
        // Arrange
        var localized: DividerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalLayoutOrientation provides LayoutOrientation.HORIZONTAL) {
                    localized = DividerPresenter().localized()
                }
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(LayoutOrientation.VERTICAL, assertNotNull(localized).orientation)
    }

    /** Verifies that explicit divider fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: DividerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalLayoutOrientation provides LayoutOrientation.HORIZONTAL) {
                    localized = DividerPresenter(
                        color = Color.Red,
                        thickness = 3.dp,
                        startIndent = 2.dp,
                        orientation = LayoutOrientation.HORIZONTAL
                    ).localized()
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.color)
        assertEquals(3.dp, result.thickness)
        assertEquals(2.dp, result.startIndent)
        assertEquals(LayoutOrientation.HORIZONTAL, result.orientation)
    }
}
