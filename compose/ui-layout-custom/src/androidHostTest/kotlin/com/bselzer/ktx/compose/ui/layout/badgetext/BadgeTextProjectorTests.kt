package com.bselzer.ktx.compose.ui.layout.badgetext

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class BadgeTextProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the badge text renders its text. */
    @Test
    fun projection_RendersText() {
        // Arrange
        val interactor = BadgeTextInteractor(text = TextInteractor("New"))

        // Act
        rule.setContent {
            MaterialTheme {
                BadgeTextProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("New").assertExists()
    }
}
