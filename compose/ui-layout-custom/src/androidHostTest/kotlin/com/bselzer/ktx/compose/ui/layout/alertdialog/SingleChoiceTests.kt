package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.singlechoice.SingleChoiceInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.singlechoice.SingleChoicePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class SingleChoiceTests {
    /** Verifies that a single choice interactor exposes its values and selection callback. */
    @Test
    fun interactor_ExposesValuesAndSelection() {
        // Arrange
        val changed = mutableListOf<String>()
        val interactor = SingleChoiceInteractor(
            selected = "b",
            values = listOf("a", "b"),
            getLabel = { it.uppercase() },
            onSelection = { changed += it }
        )

        // Act / Assert
        assertEquals("b", interactor.selected)
        assertEquals(listOf("a", "b"), interactor.values)
        assertEquals("A", interactor.getLabel("a"))
        interactor.onSelection("a")
        assertEquals(listOf("a"), changed)
    }

    /** Verifies that a single choice interactor supports no selection. */
    @Test
    fun interactor_WithNoSelection_AllowsNull() {
        // Arrange
        val interactor = SingleChoiceInteractor<String>(
            selected = null,
            values = emptyList(),
            getLabel = { it },
            onSelection = {}
        )

        // Act / Assert
        assertNull(interactor.selected)
        assertEquals(emptyList(), interactor.values)
    }

    /** Verifies that single choice presenters merge their nested presenters. */
    @Test
    fun presenter_Merge() {
        // Arrange
        val first = SingleChoicePresenter()
        val second = SingleChoicePresenter(text = TextPresenter(maxLines = 3))

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.text.maxLines)
        assertEquals(SingleChoicePresenter.Default.radioButton, result.radioButton)
    }
}
