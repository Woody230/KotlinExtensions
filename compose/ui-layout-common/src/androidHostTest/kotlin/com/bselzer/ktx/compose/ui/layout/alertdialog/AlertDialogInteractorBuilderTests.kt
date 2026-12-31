package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.compose.foundation.layout.Box
import androidx.compose.material.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class AlertDialogInteractorBuilderTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the builder maps text, state, and close callbacks. */
    @Test
    fun build_MapsConfigurationAndCallbacks() {
        // Arrange
        val state = mutableStateOf(DialogState.OPENED)
        var closed = 0
        var positiveClicked = false
        var interactor: AlertDialogInteractor? = null

        // Act
        rule.setContent {
            val builder = AlertDialogInteractor.Builder(state = state, onClose = { closed++ })
            builder.title = "Title"
            builder.positiveText = "Ok"
            builder.negativeText = "Cancel"
            builder.neutralText = "Reset"
            builder.closeOnPositive { positiveClicked = true }
            interactor = builder.build()
        }
        rule.waitForIdle()

        // Assert
        val dialog = assertNotNull(interactor)
        assertEquals("Title", dialog.title?.text?.text)
        assertEquals("OK", dialog.positiveButton?.text?.text?.text)
        assertEquals("CANCEL", dialog.negativeButton?.text?.text?.text)
        assertEquals("RESET", dialog.neutralButton?.text?.text?.text)
        assertEquals(DialogState.OPENED, dialog.state)

        rule.runOnIdle { dialog.positiveButton?.button?.onClick?.invoke() }
        rule.waitForIdle()

        assertTrue(positiveClicked)
        assertEquals(DialogState.CLOSED, state.value)
        assertEquals(1, closed)
    }

    /** Verifies that omitting button text omits the buttons. */
    @Test
    fun build_WithoutButtonText_OmitsButtons() {
        // Arrange
        var interactor: AlertDialogInteractor? = null

        // Act
        rule.setContent {
            interactor = AlertDialogInteractor.Builder(state = mutableStateOf(DialogState.OPENED)).build()
        }
        rule.waitForIdle()

        // Assert
        val dialog = assertNotNull(interactor)
        assertNull(dialog.negativeButton)
        assertNull(dialog.neutralButton)
        assertNull(dialog.positiveButton)
        assertNull(dialog.title)
    }

    /** Verifies that a dismissing action returning opened keeps the dialog open. */
    @Test
    fun build_WithDismissKeepingOpen_DoesNotClose() {
        // Arrange
        val state = mutableStateOf(DialogState.OPENED)
        var closed = 0
        var dismissed = false
        var interactor: AlertDialogInteractor? = null

        // Act
        rule.setContent {
            val builder = AlertDialogInteractor.Builder(state = state, onClose = { closed++ })
            builder.onDismissRequest = {
                dismissed = true
                DialogState.OPENED
            }
            interactor = builder.build()
        }
        rule.waitForIdle()

        val dialog = assertNotNull(interactor)
        rule.runOnIdle { dialog.onDismissRequest() }
        rule.waitForIdle()

        // Assert
        assertTrue(dismissed)
        assertEquals(DialogState.OPENED, state.value)
        assertEquals(0, closed)
    }

    /** Verifies that the openOnClick modifier opens the dialog state. */
    @Test
    fun openOnClick_OpensState() {
        // Arrange
        val state = mutableStateOf(DialogState.CLOSED)

        // Act
        rule.setContent {
            Box(modifier = state.openOnClick()) {
                Text("Open")
            }
        }
        rule.onNodeWithText("Open").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(DialogState.OPENED, state.value)
    }
}
