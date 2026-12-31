package com.bselzer.ktx.compose.ui.layout.preference.text

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class TextPreferencePresenterTests {
    /** Verifies that text preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = TextPreferencePresenter(
            image = ImagePresenter(alpha = 0.5f),
            title = TextPresenter(maxLines = 1),
            subtitle = TextPresenter(maxLines = 2)
        )
        val second = TextPreferencePresenter(
            title = TextPresenter(maxLines = 3),
            subtitle = TextPresenter(maxLines = 4)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(0.5f, result.image.alpha)
        assertEquals(3, result.title.maxLines)
        assertEquals(4, result.subtitle.maxLines)
    }

    /** Verifies that text preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(TextPreferencePresenter.Default, TextPreferencePresenter())
    }
}
