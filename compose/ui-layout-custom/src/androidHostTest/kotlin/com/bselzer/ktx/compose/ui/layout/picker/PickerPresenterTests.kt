package com.bselzer.ktx.compose.ui.layout.picker

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class PickerPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized picker uses the default animation offset. */
    @Test
    fun localized_UsesDefaultAnimationOffset() {
        // Arrange
        var localized: PickerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = PickerPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(18.dp, result.animationOffset)
        assertEquals(TextPresenter.Default, result.text)
        assertEquals(IconPresenter.Default, result.icon)
    }

    /** Verifies that explicit picker fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: PickerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = PickerPresenter(
                    text = TextPresenter(maxLines = 2),
                    icon = IconPresenter(tint = Color.Red),
                    animationOffset = 24.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(24.dp, result.animationOffset)
        assertEquals(2, result.text.maxLines)
        assertEquals(Color.Red, result.icon.tint)
    }
}
