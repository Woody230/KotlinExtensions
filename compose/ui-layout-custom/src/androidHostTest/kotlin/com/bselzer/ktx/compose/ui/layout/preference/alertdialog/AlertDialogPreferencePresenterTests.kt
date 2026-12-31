package com.bselzer.ktx.compose.ui.layout.preference.alertdialog

import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogPresenter
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.preference.PreferencePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class AlertDialogPreferencePresenterTests {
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
}
