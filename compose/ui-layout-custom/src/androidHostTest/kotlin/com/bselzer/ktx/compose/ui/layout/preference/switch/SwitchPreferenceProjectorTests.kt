package com.bselzer.ktx.compose.ui.layout.preference.switch

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.preference.PreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.switch.SwitchInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SwitchPreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a switch preference renders and toggles its switch. */
    @Test
    fun projection_RendersAndTogglesSwitch() {
        // Arrange
        val changes = mutableListOf<Boolean>()
        val interactor = SwitchPreferenceInteractor(
            preference = PreferenceInteractor(
                title = "Title",
                subtitle = "Subtitle",
                painter = ColorPainter(Color.Red),
                contentDescription = "Preference icon"
            ),
            switch = SwitchInteractor(
                checked = false,
                onCheckedChange = { changes += it }
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                SwitchPreferenceProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Subtitle").assertExists()
        rule.onNodeWithContentDescription("Preference icon").assertExists()
        rule.onNode(isToggleable()).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(listOf(true), changes)
    }
}
