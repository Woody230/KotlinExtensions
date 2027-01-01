package com.bselzer.ktx.compose.ui.layout.preference.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogPresenter
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.preference.PreferencePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class AlertDialogPreferencePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that alert dialog preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = AlertDialogPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 1))
            ),
            dialog = AlertDialogPresenter(backgroundColor = Color.Red)
        )
        val second = AlertDialogPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 3))
            ),
            dialog = AlertDialogPresenter(backgroundColor = Color.Blue, contentColor = Color.Yellow)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.preference.description.title.maxLines)
        assertEquals(Color.Blue, result.dialog.backgroundColor)
        assertEquals(Color.Yellow, result.dialog.contentColor)
    }

    /** Verifies that alert dialog preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(AlertDialogPreferencePresenter.Default, AlertDialogPreferencePresenter())
    }

    /** Verifies that the localized presenter applies the description title defaults to the dialog. */
    @Test
    fun localized_UsesTitleDefaults() {
        // Arrange
        var localized: AlertDialogPreferencePresenter? = null
        var expectedTitleStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTitleStyle = MaterialTheme.typography.subtitle1
                localized = AlertDialogPreferencePresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(FontWeight.Bold, result.dialog.title.fontWeight)
        assertEquals(TextOverflow.Visible, result.dialog.title.overflow)
        assertEquals(expectedTitleStyle, result.dialog.title.textStyle)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: AlertDialogPreferencePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = AlertDialogPreferencePresenter(
                    preference = PreferencePresenter(
                        description = DescriptionPresenter(title = TextPresenter(maxLines = 3))
                    ),
                    dialog = AlertDialogPresenter(
                        title = TextPresenter(
                            fontWeight = FontWeight.Normal,
                            maxLines = 2
                        ),
                        backgroundColor = Color.Red
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(FontWeight.Normal, result.dialog.title.fontWeight)
        assertEquals(2, result.dialog.title.maxLines)
        assertEquals(Color.Red, result.dialog.backgroundColor)
        assertEquals(3, result.preference.description.title.maxLines)
    }
}
