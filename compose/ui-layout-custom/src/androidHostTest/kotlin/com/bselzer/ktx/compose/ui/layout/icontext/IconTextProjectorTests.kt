package com.bselzer.ktx.compose.ui.layout.icontext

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
class IconTextProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the icon text renders its icon and text. */
    @Test
    fun projection_RendersIconAndText() {
        // Arrange
        val interactor = IconTextInteractor(
            icon = IconInteractor(
                painter = ColorPainter(Color.Red),
                contentDescription = "Icon"
            ),
            text = TextInteractor("Icon text")
        )

        // Act
        rule.setContent {
            MaterialTheme {
                IconTextProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Icon").assertExists()
        rule.onNodeWithText("Icon text").assertExists()
    }
}
