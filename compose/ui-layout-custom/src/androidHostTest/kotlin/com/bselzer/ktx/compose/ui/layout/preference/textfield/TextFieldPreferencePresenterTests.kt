package com.bselzer.ktx.compose.ui.layout.preference.textfield

import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogPresenter
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.preference.PreferencePresenter
import com.bselzer.ktx.compose.ui.layout.preference.alertdialog.AlertDialogPreferencePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import com.bselzer.ktx.compose.ui.layout.textfield.TextFieldPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class TextFieldPreferencePresenterTests {
    /** Verifies that text field preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = TextFieldPreferencePresenter(
            preference = AlertDialogPreferencePresenter(
                preference = PreferencePresenter(
                    description = DescriptionPresenter(title = TextPresenter(maxLines = 1))
                )
            ),
            inputDescription = TextPresenter(maxLines = 2),
            input = TextFieldPresenter(maxLines = 3)
        )
        val second = TextFieldPreferencePresenter(
            preference = AlertDialogPreferencePresenter(
                preference = PreferencePresenter(
                    description = DescriptionPresenter(title = TextPresenter(maxLines = 4))
                ),
                dialog = AlertDialogPresenter(backgroundColor = Color.Blue)
            ),
            inputDescription = TextPresenter(maxLines = 5),
            input = TextFieldPresenter(maxLines = 6)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(4, result.preference.preference.description.title.maxLines)
        assertEquals(Color.Blue, result.preference.dialog.backgroundColor)
        assertEquals(5, result.inputDescription.maxLines)
        assertEquals(6, result.input.maxLines)
    }

    /** Verifies that text field preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(TextFieldPreferencePresenter.Default, TextFieldPreferencePresenter())
    }
}
