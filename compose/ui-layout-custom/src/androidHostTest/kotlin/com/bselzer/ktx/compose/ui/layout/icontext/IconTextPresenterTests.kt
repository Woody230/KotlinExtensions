package com.bselzer.ktx.compose.ui.layout.icontext

import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.divider.DividerPresenter
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.row.RowPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class IconTextPresenterTests {
    /** Verifies that icon text presenters merge container, icon, and text presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = IconTextPresenter(
            container = RowPresenter(divider = DividerPresenter(color = Color.Red)),
            icon = IconPresenter(tint = Color.Red),
            text = TextPresenter(maxLines = 1)
        )
        val second = IconTextPresenter(
            container = RowPresenter(prepend = TriState.TRUE),
            icon = IconPresenter(tint = Color.Blue),
            text = TextPresenter(maxLines = 2)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(TriState.TRUE, result.container.prepend)
        assertEquals(Color.Red, result.container.divider.color)
        assertEquals(Color.Blue, result.icon.tint)
        assertEquals(2, result.text.maxLines)
    }
}
