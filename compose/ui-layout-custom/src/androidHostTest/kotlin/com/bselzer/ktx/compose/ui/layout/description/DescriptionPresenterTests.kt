package com.bselzer.ktx.compose.ui.layout.description

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.divider.DividerPresenter
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class DescriptionPresenterTests {
    /** Verifies that description presenters merge container, title, and subtitle. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = DescriptionPresenter(
            container = ColumnPresenter(
                divider = DividerPresenter(color = Color.Red, thickness = 2.dp),
                prepend = TriState.TRUE,
                append = TriState.TRUE
            ),
            title = TextPresenter(maxLines = 1),
            subtitle = TextPresenter(maxLines = 2)
        )
        val second = DescriptionPresenter(
            container = ColumnPresenter(
                divider = DividerPresenter(color = Color.Blue),
                prepend = TriState.FALSE
            ),
            title = TextPresenter(maxLines = 3),
            subtitle = TextPresenter(maxLines = 4)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.title.maxLines)
        assertEquals(4, result.subtitle.maxLines)
        assertEquals(Color.Blue, result.container.divider.color)
        assertEquals(2.dp, result.container.divider.thickness)
        assertEquals(TriState.FALSE, result.container.prepend)
        assertEquals(TriState.TRUE, result.container.append)
    }
}
