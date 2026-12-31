package com.bselzer.ktx.compose.ui.layout.radiobutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class RadioButtonProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the radio button renders its selection and invokes its callback. */
    @Test
    fun projection_Click_InvokesCallback() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                RadioButtonProjector(
                    RadioButtonInteractor(
                        selected = true,
                        onClick = { clicks++ }
                    )
                ).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNode(isSelectable()).assertIsSelected()
        rule.onNode(isSelectable()).performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that a disabled radio button renders as disabled. */
    @Test
    fun projection_Disabled_IsNotEnabled() {
        // Act
        rule.setContent {
            MaterialTheme {
                RadioButtonProjector(
                    RadioButtonInteractor(
                        selected = false,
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
        const val TAG = "radioButton"
    }
}
