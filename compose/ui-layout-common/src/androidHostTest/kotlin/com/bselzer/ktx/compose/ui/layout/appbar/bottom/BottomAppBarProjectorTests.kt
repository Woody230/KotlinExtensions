package com.bselzer.ktx.compose.ui.layout.appbar.bottom

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class BottomAppBarProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the bottom app bar renders its navigation and action icons. */
    @Test
    fun projection_RendersNavigationAndActions() {
        // Arrange
        var navigationClicks = 0
        val interactor = BottomAppBarInteractor(
            navigation = IconButtonInteractor(
                icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Navigation"),
                onClick = { navigationClicks++ }
            ),
            actions = listOf(
                IconButtonInteractor(
                    icon = IconInteractor(painter = ColorPainter(Color.Blue), contentDescription = "Action"),
                    onClick = {}
                )
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                BottomAppBarProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Action").assertExists()
        rule.onNodeWithContentDescription("Navigation").performClick()
        rule.waitForIdle()
        assertEquals(1, navigationClicks)
    }
}

