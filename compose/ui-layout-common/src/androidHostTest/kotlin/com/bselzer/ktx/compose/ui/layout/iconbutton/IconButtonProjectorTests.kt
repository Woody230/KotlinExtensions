package com.bselzer.ktx.compose.ui.layout.iconbutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class IconButtonProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that clicking the icon button invokes its callback. */
    @Test
    fun projection_Click_InvokesCallback() {
        // Arrange
        var clicks = 0
        val interactor = IconButtonInteractor(
            icon = IconInteractor(
                painter = ColorPainter(Color.Red),
                contentDescription = "Action"
            ),
            onClick = { clicks++ }
        )

        // Act
        rule.setContent {
            MaterialTheme {
                IconButtonProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Action").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a disabled icon button renders as disabled. */
    @Test
    fun projection_Disabled_IsNotEnabled() {
        // Arrange
        val interactor = IconButtonInteractor(
            enabled = false,
            icon = IconInteractor(
                painter = ColorPainter(Color.Red),
                contentDescription = "Action"
            ),
            onClick = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                IconButtonProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Action").assertIsNotEnabled()
    }
}
