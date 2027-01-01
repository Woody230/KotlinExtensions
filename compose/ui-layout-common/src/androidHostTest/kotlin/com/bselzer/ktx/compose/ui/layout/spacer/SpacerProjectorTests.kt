package com.bselzer.ktx.compose.ui.layout.spacer

import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SpacerProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the spacer renders with the requested size. */
    @Test
    fun projection_RendersWithModifierSize() {
        // Act
        rule.setContent {
            MaterialTheme {
                SpacerProjector(SpacerInteractor.Default).Projection(
                    Modifier
                        .size(width = 20.dp, height = 10.dp)
                        .testTag(TAG)
                )
            }
        }
        rule.waitForIdle()

        // Assert
        val bounds = rule.onNodeWithTag(TAG).getUnclippedBoundsInRoot()
        assertEquals(20f, (bounds.right - bounds.left).value, 0.5f)
        assertEquals(10f, (bounds.bottom - bounds.top).value, 0.5f)
    }

    private companion object {
        const val TAG = "spacer"
    }
}
