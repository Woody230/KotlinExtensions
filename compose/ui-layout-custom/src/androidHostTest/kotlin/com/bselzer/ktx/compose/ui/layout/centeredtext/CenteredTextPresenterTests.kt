package com.bselzer.ktx.compose.ui.layout.centeredtext

import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.spacer.SpacerPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class CenteredTextPresenterTests {
    /** Verifies that centered text presenters merge start, end, and spacer presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = CenteredTextPresenter(
            start = TextPresenter(maxLines = 1),
            end = TextPresenter(maxLines = 2)
        )
        val second = CenteredTextPresenter(
            start = TextPresenter(maxLines = 3),
            end = TextPresenter(maxLines = 4),
            spacer = SpacerPresenter(modifier = ModularPadding(all = 2.dp))
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.start.maxLines)
        assertEquals(4, result.end.maxLines)
        assertSame(second.spacer.modifier, result.spacer.modifier)
    }
}
