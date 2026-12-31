package com.bselzer.ktx.compose.ui.layout.dropdown.menu

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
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
class DropdownMenuProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that an expanded dropdown menu renders its icons and invokes callbacks. */
    @Test
    fun projection_Expanded_RendersIcons() {
        // Arrange
        var clicks = 0
        val interactor = DropdownMenuInteractor(
            expanded = true,
            icons = listOf(
                IconButtonInteractor(
                    icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Action"),
                    onClick = { clicks++ }
                )
            ),
            onDismissRequest = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DropdownMenuProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Action").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a collapsed dropdown menu does not render its icons. */
    @Test
    fun projection_Collapsed_DoesNotRenderIcons() {
        // Arrange
        val interactor = DropdownMenuInteractor(
            expanded = false,
            icons = listOf(
                IconButtonInteractor(
                    icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Action"),
                    onClick = {}
                )
            ),
            onDismissRequest = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DropdownMenuProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(
            0,
            rule.onAllNodesWithContentDescription("Action").fetchSemanticsNodes().size
        )
    }
}

