package com.bselzer.ktx.compose.ui.layout.drawer.header

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.description.DescriptionInteractor
import com.bselzer.ktx.compose.ui.layout.image.ImageInteractor
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class DrawerHeaderProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a drawer header renders its image and description. */
    @Test
    fun projection_RendersImageAndDescription() {
        // Arrange
        val interactor = DrawerHeaderInteractor(
            image = ImageInteractor(
                painter = ColorPainter(Color.Red),
                contentDescription = "Drawer image"
            ),
            description = DescriptionInteractor(title = "Header title", subtitle = "Header subtitle")
        )
        val presenter = DrawerHeaderPresenter(
            image = ImagePresenter(modifier = ModularSize(24.dp, 24.dp))
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DrawerHeaderProjector(interactor, presenter).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Drawer image").assertExists()
        rule.onNodeWithText("Header title").assertExists()
        rule.onNodeWithText("Header subtitle").assertExists()
    }

    /** Verifies that a drawer header renders with the default presenter. */
    @Test
    fun projection_WithDefaultPresenter_RendersDescription() {
        // Arrange
        val interactor = DrawerHeaderInteractor(
            description = DescriptionInteractor(title = "Header title", subtitle = null)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DrawerHeaderProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Header title").assertExists()
    }
}
