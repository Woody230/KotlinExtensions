package com.bselzer.ktx.compose.ui.layout.alertdialog.singlechoice

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class SingleChoicePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized presenter uses the body text style. */
    @Test
    fun localized_UsesBodyTextStyle() {
        // Arrange
        var localized: SingleChoicePresenter? = null
        var expectedTextStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTextStyle = MaterialTheme.typography.body1
                localized = SingleChoicePresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(expectedTextStyle, assertNotNull(localized).text.textStyle)
    }

    /** Verifies that explicit single choice fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: SingleChoicePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SingleChoicePresenter(
                    text = TextPresenter(
                        maxLines = 2,
                        overflow = TextOverflow.Visible
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(2, result.text.maxLines)
        assertEquals(TextOverflow.Visible, result.text.overflow)
    }
}
