package com.bselzer.ktx.compose.ui.layout.badge

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class BadgeProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the badge renders its content. */
    @Test
    fun projection_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                BadgeProjector().Projection {
                    Text("1")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("1").assertExists()
    }
}
