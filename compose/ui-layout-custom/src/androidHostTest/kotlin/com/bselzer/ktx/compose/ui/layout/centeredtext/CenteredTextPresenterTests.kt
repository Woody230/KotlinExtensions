package com.bselzer.ktx.compose.ui.layout.centeredtext

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.spacer.SpacerPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class CenteredTextPresenterTests {
    @get:Rule
    val rule = createComposeRule()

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

    /** Verifies that the localized presenter fills width and wraps height. */
    @Test
    fun localized_UsesDefaultSize() {
        // Arrange
        var localized: CenteredTextPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = CenteredTextPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(
            ModularSize.FillWidth then ModularSize.WrapHeight,
            assertNotNull(localized).modifier
        )
    }

    /** Verifies that explicit centered text fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: CenteredTextPresenter? = null
        val modifier = ModularPadding(all = 4.dp)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = CenteredTextPresenter(
                    modifier = modifier,
                    start = TextPresenter(maxLines = 2),
                    end = TextPresenter(maxLines = 3)
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertSame(modifier, result.modifier)
        assertEquals(2, result.start.maxLines)
        assertEquals(3, result.end.maxLines)
    }
}
