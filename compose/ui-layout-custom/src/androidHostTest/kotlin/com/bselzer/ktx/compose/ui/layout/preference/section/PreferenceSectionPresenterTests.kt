package com.bselzer.ktx.compose.ui.layout.preference.section

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class PreferenceSectionPresenterTests {
    /** Verifies that preference section presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = PreferenceSectionPresenter(
            image = ImagePresenter(alpha = 0.5f),
            title = TextPresenter(maxLines = 1)
        )
        val second = PreferenceSectionPresenter(
            image = ImagePresenter(alpha = 0.25f),
            title = TextPresenter(maxLines = 3)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(0.25f, result.image.alpha)
        assertEquals(3, result.title.maxLines)
    }

    /** Verifies that preference section presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(PreferenceSectionPresenter.Default, PreferenceSectionPresenter())
    }
}
