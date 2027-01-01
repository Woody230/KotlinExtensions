package com.bselzer.ktx.compose.ui.layout.surface

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SurfaceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a non-clickable surface renders its content. */
    @Test
    fun projection_WithoutOnClick_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                SurfaceProjector(SurfaceInteractor.Default).Projection {
                    Text("Surface content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Surface content").assertExists()
    }

    /** Verifies that a clickable surface invokes its callback. */
    @Test
    fun projection_WithOnClick_InvokesCallback() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                SurfaceProjector(SurfaceInteractor(onClick = { clicks++ })).Projection {
                    Text("Clickable surface")
                }
            }
        }
        rule.waitForIdle()
        rule.onNode(hasClickAction()).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a disabled clickable surface renders its content. */
    @Test
    fun projection_DisabledClickable_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                SurfaceProjector(SurfaceInteractor(onClick = {}, enabled = false)).Projection {
                    Text("Disabled surface")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Disabled surface").assertExists()
    }
}
