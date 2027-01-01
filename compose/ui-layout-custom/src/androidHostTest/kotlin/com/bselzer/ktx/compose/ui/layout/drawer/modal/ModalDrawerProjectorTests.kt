package com.bselzer.ktx.compose.ui.layout.drawer.modal

import androidx.compose.material.DrawerState
import androidx.compose.material.DrawerValue
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.description.DescriptionInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.component.DrawerComponentInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.header.DrawerHeaderInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.section.DrawerSectionInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class ModalDrawerProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the modal drawer renders its content, header, and sections. */
    @Test
    fun projection_RendersDrawerContentAndSections() {
        // Arrange
        val interactor = ModalDrawerInteractor(
            header = DrawerHeaderInteractor(
                description = DescriptionInteractor(title = "Header title", subtitle = "Header subtitle")
            ),
            sections = listOf(
                DrawerSectionInteractor(
                    title = TextInteractor("Section title"),
                    components = listOf(
                        DrawerComponentInteractor(text = TextInteractor("Item"))
                    )
                )
            ),
            state = DrawerState(initialValue = DrawerValue.Open)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                ModalDrawerProjector(interactor).Projection {
                    Text("Drawer body")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Drawer body").assertExists()
        rule.onNodeWithText("Header title").assertExists()
        rule.onNodeWithText("Header subtitle").assertExists()
        rule.onNodeWithText("Section title").assertExists()
        rule.onNodeWithText("Item").assertExists()
    }

    /** Verifies that a drawer with default content renders its body. */
    @Test
    fun projection_WithDefaultInteractor_RendersBody() {
        // Act
        rule.setContent {
            MaterialTheme {
                ModalDrawerProjector().Projection {
                    Text("Drawer body")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Drawer body").assertExists()
    }
}
