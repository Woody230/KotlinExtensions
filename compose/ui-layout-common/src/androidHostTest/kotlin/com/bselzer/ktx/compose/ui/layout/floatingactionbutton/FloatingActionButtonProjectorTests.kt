package com.bselzer.ktx.compose.ui.layout.floatingactionbutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class FloatingActionButtonProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the icon floating action button invokes its callback. */
    @Test
    fun projection_IconButton_InvokesCallback() {
        // Arrange
        var clicks = 0
        val interactor = FloatingActionButtonInteractor(
            icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Add"),
            onClick = { clicks++ }
        )

        // Act
        rule.setContent {
            MaterialTheme {
                FloatingActionButtonProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Add").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that the extended floating action button renders its text and icon. */
    @Test
    fun projection_Extended_RendersTextAndIcon() {
        // Arrange
        val interactor = FloatingActionButtonInteractor(
            text = TextInteractor("Create"),
            icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Create icon"),
            onClick = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                FloatingActionButtonProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Create").assertExists()
        rule.onNodeWithContentDescription("Create icon").assertExists()
    }
}

