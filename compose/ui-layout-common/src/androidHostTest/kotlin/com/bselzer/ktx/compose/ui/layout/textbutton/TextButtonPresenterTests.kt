package com.bselzer.ktx.compose.ui.layout.textbutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.button.ButtonPresenter
import com.bselzer.ktx.compose.ui.layout.button.ButtonType
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class TextButtonPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized text button uses the text button type. */
    @Test
    fun localized_UsesTextButtonType() {
        // Arrange
        var localized: TextButtonPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TextButtonPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ButtonType.TEXT, result.button.type)
        assertEquals(TextPresenter.Default, result.text)
    }

    /** Verifies that explicit text button fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: TextButtonPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TextButtonPresenter(
                    button = ButtonPresenter(type = ButtonType.OUTLINED),
                    text = TextPresenter(maxLines = 2)
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ButtonType.OUTLINED, result.button.type)
        assertEquals(2, result.text.maxLines)
    }
}
