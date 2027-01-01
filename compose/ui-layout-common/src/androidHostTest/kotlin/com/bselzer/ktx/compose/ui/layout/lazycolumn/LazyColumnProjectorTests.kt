package com.bselzer.ktx.compose.ui.layout.lazycolumn

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.divider.DividerInteractor
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.modifier.interactable.Clickable
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class LazyColumnProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the lazy column renders its items. */
    @Test
    fun projection_RendersItems() {
        // Arrange
        val projector = LazyColumnProjector(
            interactor = LazyColumnInteractor(items = listOf("A", "B", "C"))
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection { _, item -> Text(item) }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("A").assertExists()
        rule.onNodeWithText("B").assertExists()
        rule.onNodeWithText("C").assertExists()
    }

    /** Verifies that the lazy column inserts dividers between, before, and after items. */
    @Test
    fun projection_WithDividers_PlacesDividers() {
        // Arrange
        var clicks = 0
        val projector = LazyColumnProjector(
            interactor = LazyColumnInteractor(
                divider = DividerInteractor(modifier = Clickable { clicks++ }),
                items = listOf("A", "B")
            ),
            presenter = LazyColumnPresenter(
                prepend = TriState.TRUE,
                append = TriState.TRUE
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection { _, item -> Text(item) }
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(3, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }
}
