package com.bselzer.ktx.compose.ui.layout.snackbarhost

import androidx.compose.material.MaterialTheme
import androidx.compose.material.SnackbarDuration
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.SnackbarResult
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import java.util.concurrent.atomic.AtomicReference
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SnackbarHostProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the snackbar host renders and handles a snackbar from its state. */
    @Test
    fun projection_ShowsCurrentSnackbar() {
        // Arrange
        val hostState = SnackbarHostState()
        val result = AtomicReference<SnackbarResult?>(null)

        // Act
        rule.setContent {
            MaterialTheme {
                SnackbarHostProjector(
                    interactor = SnackbarHostInteractor(state = hostState),
                    presenter = SnackbarHostPresenter()
                ).Projection()
                LaunchedEffect(hostState) {
                    result.set(
                        hostState.showSnackbar(
                            message = "Host message",
                            actionLabel = "Undo",
                            duration = SnackbarDuration.Indefinite
                        )
                    )
                }
            }
        }
        rule.waitUntil(timeoutMillis = TIMEOUT) {
            rule.onAllNodesWithText("Host message").fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithText("Host message").assertExists()
        rule.onNodeWithText("Undo").performClick()
        rule.waitUntil(timeoutMillis = TIMEOUT) { result.get() != null }

        // Assert
        assertEquals(SnackbarResult.ActionPerformed, result.get())
    }

    private companion object {
        const val TIMEOUT = 5000L
    }
}
