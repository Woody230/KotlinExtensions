package com.bselzer.ktx.compose.ui.layout.drawer.component

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class DrawerComponentProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a drawer component renders its icon and text. */
    @Test
    fun projection_RendersIconAndText() {
        // Arrange
        val interactor = DrawerComponentInteractor(
            icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Icon"),
            text = TextInteractor("Item")
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DrawerComponentProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Icon").assertExists()
        rule.onNodeWithText("Item").assertExists()
    }
}
