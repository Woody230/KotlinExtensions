package com.bselzer.ktx.compose.ui.layout.preference

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.preference.alertdialog.AlertDialogPreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.preference.duration.DurationPreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.preference.duration.DurationPreferencePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import kotlin.time.DurationUnit
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class PreferenceTests {
    /** Verifies that preference constants have their expected default values. */
    @Test
    fun constants() {
        // Act / Assert
        assertEquals(25.dp, PreferenceConstants.Spacing)
        assertEquals(5.dp, PreferenceConstants.Thickness)
        assertEquals(48.dp, PreferenceConstants.ImageSize)
        assertEquals(10.dp, PreferenceConstants.SectionSpacing)
    }

    /** Verifies that the preference interactor convenience constructor maps its arguments. */
    @Test
    fun preferenceInteractor_ConvenienceConstructor() {
        // Arrange
        val painter = ColorPainter(Color.Red)

        // Act
        val interactor = PreferenceInteractor(
            title = "Title",
            subtitle = "Subtitle",
            painter = painter,
            contentDescription = "Description"
        )

        // Assert
        assertEquals(painter, interactor.image.painter)
        assertEquals("Description", interactor.image.contentDescription)
        assertEquals("Title", interactor.description.title.text.text)
        assertEquals("Subtitle", interactor.description.subtitle?.text?.text)
    }

    /** Verifies that preference presenters merge their nested presenters. */
    @Test
    fun preferencePresenter_Merge() {
        // Arrange
        val first = PreferencePresenter()
        val second = PreferencePresenter(description = com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter(title = TextPresenter(maxLines = 3)))

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.description.title.maxLines)
    }

    /** Verifies that a duration preference exposes its defaults. */
    @Test
    fun durationPreferenceInteractor_Defaults() {
        // Arrange
        val preference = AlertDialogPreferenceInteractor(
            preference = PreferenceInteractor("Title", "Subtitle", ColorPainter(Color.Red)),
            dialog = com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor(
                onDismissRequest = {}
            )
        )
        val interactor = DurationPreferenceInteractor(
            preference = preference,
            upIcon = icon(),
            downIcon = icon(),
            amount = 5,
            unit = DurationUnit.SECONDS,
            onValueChange = { _, _ -> }
        )

        // Act / Assert
        assertEquals(5, interactor.amount)
        assertEquals(DurationUnit.SECONDS, interactor.unit)
        assertEquals(1..Int.MAX_VALUE, interactor.amountRange)
        assertEquals(DurationUnit.values().toList(), interactor.units)
        assertEquals("Seconds", interactor.unitLabel(DurationUnit.SECONDS))
    }

    /** Verifies that a duration preference presenter merges its nested presenters. */
    @Test
    fun durationPreferencePresenter_Merge() {
        // Arrange
        val first = DurationPreferencePresenter()
        val second = DurationPreferencePresenter(picker = com.bselzer.ktx.compose.ui.layout.picker.PickerPresenter(text = TextPresenter(maxLines = 2)))

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(2, result.picker.text.maxLines)
        assertNotNull(result.preference)
    }

    /** Verifies that a checkbox preference exposes its nested checkbox. */
    @Test
    fun checkboxPreference() {
        // Arrange
        val preference = PreferenceInteractor("Title", "Subtitle", ColorPainter(Color.Red))
        val checkbox = com.bselzer.ktx.compose.ui.layout.checkbox.CheckboxInteractor(checked = true, enabled = false)

        // Act
        val interactor = com.bselzer.ktx.compose.ui.layout.preference.checkbox.CheckboxPreferenceInteractor(
            preference = preference,
            checkbox = checkbox
        )

        // Assert
        assertEquals(preference, interactor.preference)
        assertEquals(true, interactor.checkbox.checked)
        assertEquals(false, interactor.checkbox.enabled)
        assertNull(interactor.checkbox.onCheckedChange)
    }

    /** Verifies that a switch preference exposes its nested switch. */
    @Test
    fun switchPreference() {
        // Arrange
        val preference = PreferenceInteractor("Title", "Subtitle", ColorPainter(Color.Red))
        val switch = com.bselzer.ktx.compose.ui.layout.switch.SwitchInteractor(checked = false)

        // Act
        val interactor = com.bselzer.ktx.compose.ui.layout.preference.switch.SwitchPreferenceInteractor(
            preference = preference,
            switch = switch
        )

        // Assert
        assertEquals(preference, interactor.preference)
        assertEquals(false, interactor.switch.checked)
        assertEquals(true, interactor.switch.enabled)
    }

    /** Verifies that a text field preference defaults to empty input. */
    @Test
    fun textFieldPreference() {
        // Arrange
        val preference = AlertDialogPreferenceInteractor(
            preference = PreferenceInteractor("Title", "Subtitle", ColorPainter(Color.Red)),
            dialog = com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor(onDismissRequest = {})
        )
        val interactor = com.bselzer.ktx.compose.ui.layout.preference.textfield.TextFieldPreferenceInteractor(
            preference = preference,
            inputDescription = com.bselzer.ktx.compose.ui.layout.text.TextInteractor("Description"),
            input = com.bselzer.ktx.compose.ui.layout.textfield.TextFieldInteractor(
                value = "",
                onValueChange = {}
            )
        )

        // Act / Assert
        assertEquals("", interactor.initialInput)
        assertEquals("Description", interactor.inputDescription.text.text)
    }

    /** Verifies that a text preference maps its title and subtitle. */
    @Test
    fun textPreference() {
        // Arrange
        val painter = ColorPainter(Color.Red)

        // Act
        val interactor = com.bselzer.ktx.compose.ui.layout.preference.text.TextPreferenceInteractor(
            title = "Title",
            subtitle = "Subtitle",
            painter = painter
        )

        // Assert
        assertEquals(painter, interactor.image.painter)
        assertEquals("Title", interactor.title.text.text)
        assertEquals("Subtitle", interactor.subtitle.text.text)
    }

    /** Verifies that a preference section maps its title. */
    @Test
    fun preferenceSection() {
        // Arrange
        val painter = ColorPainter(Color.Red)

        // Act
        val interactor = com.bselzer.ktx.compose.ui.layout.preference.section.PreferenceSectionInteractor(
            title = "Section",
            painter = painter
        )

        // Assert
        assertEquals(painter, interactor.image.painter)
        assertEquals("Section", interactor.title.text.text)
    }

    private fun icon() = com.bselzer.ktx.compose.ui.layout.icon.IconInteractor(
        painter = ColorPainter(Color.Black),
        contentDescription = null
    )
}
