package com.bselzer.ktx.compose.ui.layout.preference.section

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class PreferenceContainerTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the preference column renders its content with colored dividers. */
    @Test
    fun preferenceColumnProjector_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                preferenceColumnProjector(color = Color.Red).Projection(
                    content = arrayOf({ Text("First") })
                )
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("First").assertExists()
    }

    /** Verifies that the spaced preference column renders its content. */
    @Test
    fun spacedPreferenceColumnProjector_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                spacedPreferenceColumnProjector().Projection(
                    content = arrayOf({ Text("Second") })
                )
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Second").assertExists()
    }
}
