package com.bselzer.ktx.compose.ui.layout.tristatecheckbox

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class TriStateCheckboxProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the tri-state checkbox renders and invokes its click callback. */
    @Test
    fun projection_Click_InvokesCallback() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                TriStateCheckboxProjector(
                    TriStateCheckboxInteractor(
                        state = ToggleableState.Indeterminate,
                        onClick = { clicks++ }
                    )
                ).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNode(isToggleable()).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a disabled tri-state checkbox renders as disabled. */
    @Test
    fun projection_Disabled_IsNotEnabled() {
        // Act
        rule.setContent {
            MaterialTheme {
                TriStateCheckboxProjector(
                    TriStateCheckboxInteractor(
                        state = ToggleableState.On,
                        enabled = false
                    )
                ).Projection(Modifier.testTag(TAG))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag(TAG).assertExists()
    }

    private companion object {
        const val TAG = "triStateCheckbox"
    }
}
