package com.bselzer.ktx.compose.ui.layout

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bselzer.ktx.compose.ui.layout.column.ColumnInteractor
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.column.ColumnProjector
import com.bselzer.ktx.compose.ui.layout.column.spacedColumnProjector
import com.bselzer.ktx.compose.ui.layout.divider.DividerInteractor
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.modifier.interactable.Clickable
import com.bselzer.ktx.compose.ui.layout.row.RowInteractor
import com.bselzer.ktx.compose.ui.layout.row.RowPresenter
import com.bselzer.ktx.compose.ui.layout.row.RowProjector
import com.bselzer.ktx.compose.ui.layout.row.spacedRowProjector
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ColumnRowProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a column inserts dividers between items without prepend or append. */
    @Test
    fun columnWithDivider_PlacesDividersBetweenItems() {
        // Arrange
        var clicks = 0
        val projector = ColumnProjector(
            interactor = ColumnInteractor(divider = DividerInteractor(modifier = Clickable { clicks++ })),
            presenter = ColumnPresenter()
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }, { Text("C") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(2, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that a column prepends and appends dividers when configured. */
    @Test
    fun columnWithDivider_PrependsAndAppends() {
        // Arrange
        val projector = ColumnProjector(
            interactor = ColumnInteractor(divider = DividerInteractor(modifier = Clickable {})),
            presenter = ColumnPresenter(prepend = TriState.TRUE, append = TriState.TRUE)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(3, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
    }

    /** Verifies that a column without a divider does not insert any dividers. */
    @Test
    fun columnWithoutDivider_HasNoDividers() {
        // Arrange
        val projector = ColumnProjector(
            interactor = ColumnInteractor.Default,
            presenter = ColumnPresenter(prepend = TriState.TRUE, append = TriState.TRUE)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(0, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
    }

    /** Verifies that a row inserts dividers between items without prepend or append. */
    @Test
    fun rowWithDivider_PlacesDividersBetweenItems() {
        // Arrange
        var clicks = 0
        val projector = RowProjector(
            interactor = RowInteractor(divider = DividerInteractor(modifier = Clickable { clicks++ })),
            presenter = RowPresenter()
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }, { Text("C") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(2, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that a row prepends and appends dividers when configured. */
    @Test
    fun rowWithDivider_PrependsAndAppends() {
        // Arrange
        val projector = RowProjector(
            interactor = RowInteractor(divider = DividerInteractor(modifier = Clickable {})),
            presenter = RowPresenter(prepend = TriState.TRUE, append = TriState.TRUE)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(3, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
    }

    /** Verifies that a row without a divider does not insert any dividers. */
    @Test
    fun rowWithoutDivider_HasNoDividers() {
        // Arrange
        val projector = RowProjector(
            interactor = RowInteractor.Default,
            presenter = RowPresenter(prepend = TriState.TRUE, append = TriState.TRUE)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(0, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
    }

    /** Verifies that the spaced column projector inserts a clickable divider between items. */
    @Test
    fun spacedColumnProjector_InsertsDividerBetweenItems() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                val projector = spacedColumnProjector(
                    color = Color.Red,
                    thickness = 4.dp,
                    interactor = ColumnInteractor(
                        divider = DividerInteractor(modifier = Clickable { clicks++ })
                    )
                )
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(1, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that the spaced column projector supplies a default divider interactor. */
    @Test
    fun spacedColumnProjector_WithDefaultInteractor_RendersItems() {
        // Act
        rule.setContent {
            MaterialTheme {
                val projector = spacedColumnProjector(thickness = 4.dp)
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("A").assertExists()
        rule.onNodeWithText("B").assertExists()
    }

    /** Verifies that the spaced row projector inserts a clickable divider between items. */
    @Test
    fun spacedRowProjector_InsertsDividerBetweenItems() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                val projector = spacedRowProjector(
                    color = Color.Red,
                    thickness = 4.dp,
                    interactor = RowInteractor(
                        divider = DividerInteractor(modifier = Clickable { clicks++ })
                    )
                )
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(1, rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().size)
        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that the spaced row projector supplies a default divider interactor. */
    @Test
    fun spacedRowProjector_WithDefaultInteractor_RendersItems() {
        // Act
        rule.setContent {
            MaterialTheme {
                val projector = spacedRowProjector(thickness = 4.dp)
                projector.Projection(content = arrayOf({ Text("A") }, { Text("B") }))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("A").assertExists()
        rule.onNodeWithText("B").assertExists()
    }
}
