package com.bselzer.ktx.compose.ui.layout.drawer.section

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.drawer.component.DrawerComponentInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class DrawerSectionProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a drawer section renders its title and components. */
    @Test
    fun projection_RendersTitleAndComponents() {
        // Arrange
        val interactor = DrawerSectionInteractor(
            title = TextInteractor("Section title"),
            components = listOf(
                DrawerComponentInteractor(text = TextInteractor("Item"))
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DrawerSectionProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Section title").assertExists()
        rule.onNodeWithText("Item").assertExists()
    }
}
