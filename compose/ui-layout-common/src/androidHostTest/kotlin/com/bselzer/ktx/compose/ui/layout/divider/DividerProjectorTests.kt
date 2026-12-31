package com.bselzer.ktx.compose.ui.layout.divider

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.LayoutOrientation
import com.bselzer.ktx.compose.ui.layout.LocalLayoutOrientation
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class DividerProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a vertical divider renders with its configured thickness. */
    @Test
    fun projection_Vertical_RendersVerticalDivider() {
        // Arrange
        val presenter = DividerPresenter(
            color = Color.Red,
            thickness = 4.dp,
            orientation = LayoutOrientation.VERTICAL
        )

        // Act
        rule.setContent {
            MaterialTheme {
                Box(Modifier.size(100.dp, 50.dp)) {
                    DividerProjector(presenter = presenter).Projection(Modifier.testTag(TAG))
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertEquals(4f, (bounds.right - bounds.left).value, 0.5f)
        assertEquals(50f, (bounds.bottom - bounds.top).value, 0.5f)
    }

    /** Verifies that a horizontal divider renders with its configured thickness. */
    @Test
    fun projection_Horizontal_RendersHorizontalDivider() {
        // Arrange
        val presenter = DividerPresenter(
            thickness = 3.dp,
            startIndent = 5.dp,
            orientation = LayoutOrientation.HORIZONTAL
        )

        // Act
        rule.setContent {
            MaterialTheme {
                Box(Modifier.size(100.dp, 50.dp)) {
                    DividerProjector(presenter = presenter).Projection(Modifier.testTag(TAG))
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertEquals(3f, (bounds.bottom - bounds.top).value, 0.5f)
        assertTrue((bounds.right - bounds.left).value > 0f)
    }

    /** Verifies that a vertical divider supports a hairline thickness. */
    @Test
    fun projection_VerticalHairline_RendersPositiveWidth() {
        // Arrange
        val presenter = DividerPresenter(
            thickness = Dp.Hairline,
            orientation = LayoutOrientation.VERTICAL
        )

        // Act
        rule.setContent {
            MaterialTheme {
                Box(Modifier.size(100.dp, 50.dp)) {
                    DividerProjector(presenter = presenter).Projection(Modifier.testTag(TAG))
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertTrue((bounds.right - bounds.left).value > 0f)
        assertEquals(50f, (bounds.bottom - bounds.top).value, 0.5f)
    }

    /** Verifies that the default divider in a vertical layout localizes horizontally. */
    @Test
    fun projection_DefaultPresenterInVerticalLayout_UsesHorizontalDivider() {
        // Arrange

        // Act
        rule.setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalLayoutOrientation provides LayoutOrientation.VERTICAL) {
                    Box(Modifier.size(100.dp, 50.dp)) {
                        DividerProjector().Projection(Modifier.testTag(TAG))
                    }
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertEquals(1f, (bounds.bottom - bounds.top).value, 0.5f)
        assertTrue((bounds.right - bounds.left).value > 0f)
    }

    /** Verifies that the default divider in a horizontal layout localizes vertically. */
    @Test
    fun projection_DefaultPresenterInHorizontalLayout_UsesVerticalDivider() {
        // Arrange

        // Act
        rule.setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalLayoutOrientation provides LayoutOrientation.HORIZONTAL) {
                    Box(Modifier.size(100.dp, 50.dp)) {
                        DividerProjector().Projection(Modifier.testTag(TAG))
                    }
                }
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertEquals(1f, (bounds.right - bounds.left).value, 0.5f)
        assertEquals(50f, (bounds.bottom - bounds.top).value, 0.5f)
    }

    private companion object {
        const val TAG = "divider"
    }
}
