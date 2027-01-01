package com.bselzer.ktx.compose.ui.layout.progress.indicator

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class ProgressIndicatorProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a determinate circular progress indicator renders. */
    @Test
    fun projection_CircularWithProgress_Renders() {
        // Act
        rule.setContent {
            MaterialTheme {
                ProgressIndicatorProjector(
                    interactor = ProgressIndicatorInteractor(progress = 0.5f),
                    presenter = CircularIndicatorPresenter.Default
                ).Projection(Modifier.testTag("indicator"))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag("indicator").assertExists()
    }

    /** Verifies that a determinate linear progress indicator renders. */
    @Test
    fun projection_LinearWithProgress_Renders() {
        // Act
        rule.setContent {
            MaterialTheme {
                ProgressIndicatorProjector(
                    interactor = ProgressIndicatorInteractor(progress = 0.5f),
                    presenter = LinearIndicatorPresenter.Default
                ).Projection(Modifier.testTag("indicator"))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag("indicator").assertExists()
    }

    /** Verifies that an indeterminate circular progress indicator renders. */
    @Test
    fun projection_IndeterminateCircular_Renders() {
        // Act
        rule.setContent {
            MaterialTheme {
                ProgressIndicatorProjector(
                    interactor = ProgressIndicatorInteractor(progress = null),
                    presenter = CircularIndicatorPresenter.Default
                ).Projection(Modifier.testTag("indicator"))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag("indicator").assertExists()
    }

    /** Verifies that an indeterminate linear progress indicator renders. */
    @Test
    fun projection_IndeterminateLinear_Renders() {
        // Act
        rule.setContent {
            MaterialTheme {
                ProgressIndicatorProjector(
                    interactor = ProgressIndicatorInteractor(progress = null),
                    presenter = LinearIndicatorPresenter.Default
                ).Projection(Modifier.testTag("indicator"))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag("indicator").assertExists()
    }
}
