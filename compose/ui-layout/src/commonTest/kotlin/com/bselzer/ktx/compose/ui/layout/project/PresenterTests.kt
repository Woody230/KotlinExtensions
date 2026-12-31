package com.bselzer.ktx.compose.ui.layout.project

import com.bselzer.ktx.compose.ui.layout.modifier.presentable.PresentableModifier
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class PresenterTests {
    /** Verifies that merging a null presenter returns this presenter. */
    @Test
    fun merge_WithNull_ReturnsSamePresenter() {
        // Arrange
        val presenter = TestPresenter(value = 1)

        // Act
        val result = presenter.merge(null)

        // Assert
        assertSame(presenter, result)
    }

    /** Verifies that merging a presenter with itself returns itself. */
    @Test
    fun merge_WithSelf_ReturnsSamePresenter() {
        // Arrange
        val presenter = TestPresenter(value = 1)

        // Act
        val result = presenter.merge(presenter)

        // Assert
        assertSame(presenter, result)
    }

    /** Verifies that merging other presenters delegates to safe merge. */
    @Test
    fun merge_WithOther_UsesSafeMerge() {
        // Arrange
        val first = TestPresenter(value = 1)
        val second = TestPresenter(value = 2)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(2, result.value)
    }

    private data class TestPresenter(
        override val modifier: PresentableModifier = PresentableModifier,
        val value: Int
    ) : Presenter<TestPresenter>(modifier) {
        public override fun safeMerge(other: TestPresenter): TestPresenter = copy(value = other.value)
    }
}
