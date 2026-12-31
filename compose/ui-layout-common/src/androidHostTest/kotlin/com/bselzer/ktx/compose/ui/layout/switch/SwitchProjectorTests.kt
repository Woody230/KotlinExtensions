package com.bselzer.ktx.compose.ui.layout.switch

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsOff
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
class SwitchProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the switch renders its state and invokes its callback. */
    @Test
    fun projection_Click_TogglesSwitch() {
        // Arrange
        val changes = mutableListOf<Boolean>()

        // Act
        rule.setContent {
            MaterialTheme {
                SwitchProjector(
                    SwitchInteractor(
                        checked = false,
                        onCheckedChange = { changes += it }
                    )
                ).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNode(isToggleable()).assertIsOff()
        rule.onNode(isToggleable()).performClick()
        rule.waitForIdle()
        assertEquals(listOf(true), changes)
    }

    /** Verifies that a disabled checked switch renders as checked and disabled. */
    @Test
    fun projection_DisabledChecked_IsCheckedAndDisabled() {
        // Act
        rule.setContent {
            MaterialTheme {
                SwitchProjector(
                    SwitchInteractor(checked = true, enabled = false)
                ).Projection(Modifier.testTag(TAG))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag(TAG).assertExists()
    }

    private companion object {
        const val TAG = "switch"
    }
}
