package com.bselzer.ktx.compose.ui

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.shadows.ShadowToast
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ShowAlertTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that an alert displays its message as a toast. */
    @Test
    fun showAlert_DisplaysToast() {
        // Act
        rule.setContent {
            ShowAlert(title = "Title", message = "Message", type = AlertType.ERROR)
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Message", ShadowToast.getTextOfLatestToast())
    }

    /** Verifies that an informational alert has short duration. */
    @Test
    fun showAlert_InformationalDuration() {
        // Act
        rule.setContent {
            ShowAlert(title = "Title", message = "Message", type = AlertType.INFO)
        }
        rule.waitForIdle()

        // Assert
        assertEquals(android.widget.Toast.LENGTH_SHORT, ShadowToast.getLatestToast().duration)
    }
}
