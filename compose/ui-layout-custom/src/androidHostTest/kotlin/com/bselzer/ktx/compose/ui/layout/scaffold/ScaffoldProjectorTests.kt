package com.bselzer.ktx.compose.ui.layout.scaffold

import androidx.compose.material.DrawerState
import androidx.compose.material.DrawerValue
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.appbar.bottom.BottomAppBarInteractor
import com.bselzer.ktx.compose.ui.layout.appbar.top.TopAppBarInteractor
import com.bselzer.ktx.compose.ui.layout.description.DescriptionInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.header.DrawerHeaderInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.modal.ModalDrawerInteractor
import com.bselzer.ktx.compose.ui.layout.floatingactionbutton.FloatingActionButtonInteractor
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ScaffoldProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the scaffold renders its bars, content, and floating action button. */
    @Test
    fun projection_RendersBarsContentAndFab() {
        // Arrange
        var fabClicks = 0
        val interactor = ScaffoldInteractor(
            topBar = TopAppBarInteractor(title = TextInteractor("Top bar")),
            bottomBar = BottomAppBarInteractor(),
            floatingActionButton = FloatingActionButtonInteractor(
                icon = IconInteractor(
                    painter = ColorPainter(Color.Red),
                    contentDescription = "Add"
                ),
                onClick = { fabClicks++ }
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                ScaffoldProjector(interactor).Projection { _ ->
                    Text("Body")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Top bar").assertExists()
        rule.onNodeWithText("Body").assertExists()
        rule.onNodeWithContentDescription("Add").assertExists()
        rule.onNode(hasClickAction()).performClick()
        rule.waitForIdle()
        assertEquals(1, fabClicks)
    }

    /** Verifies that the scaffold renders its drawer content. */
    @Test
    fun projection_WithDrawer_RendersDrawerContent() {
        // Arrange
        val interactor = ScaffoldInteractor(
            drawer = ModalDrawerInteractor(
                header = DrawerHeaderInteractor(
                    description = DescriptionInteractor(title = "Drawer title", subtitle = null)
                ),
                state = DrawerState(initialValue = DrawerValue.Open)
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                ScaffoldProjector(interactor).Projection { _ ->
                    Text("Body")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Drawer title").assertExists()
    }

    /** Verifies that the scaffold renders its content with default interactor and presenter. */
    @Test
    fun projection_WithDefaults_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                ScaffoldProjector().Projection { _ ->
                    Text("Default body")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Default body").assertExists()
    }
}
