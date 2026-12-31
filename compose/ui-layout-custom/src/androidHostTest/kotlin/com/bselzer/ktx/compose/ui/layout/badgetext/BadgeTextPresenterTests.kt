package com.bselzer.ktx.compose.ui.layout.badgetext

import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.badge.BadgePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class BadgeTextPresenterTests {
    /** Verifies that badge text presenters merge badge and text presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = BadgeTextPresenter(
            badge = BadgePresenter(backgroundColor = Color.Red),
            text = TextPresenter(maxLines = 1)
        )
        val second = BadgeTextPresenter(
            badge = BadgePresenter(contentColor = Color.Blue),
            text = TextPresenter(maxLines = 2)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Red, result.badge.backgroundColor)
        assertEquals(Color.Blue, result.badge.contentColor)
        assertEquals(2, result.text.maxLines)
    }
}
