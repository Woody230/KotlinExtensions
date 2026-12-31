package com.bselzer.ktx.compose.ui.layout.image.async

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImageInteractor
import kotlinx.coroutines.CompletableDeferred
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class AsyncImageProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a painter projector transitions from loading to success. */
    @Test
    fun painterProjector_TransitionsFromLoadingToSuccess() {
        // Arrange
        val loading = ImageInteractor(painter = ColorPainter(Color.Gray), contentDescription = "Loading")
        val painter = CompletableDeferred<Painter?>()
        val interactor = AsyncPainterInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { painter.await() },
            loadingImage = loading
        )

        // Act
        rule.setContent { AsyncPainterProjector(interactor).Projection() }
        rule.waitForIdle()

        // Assert
        rule.onAllNodesWithContentDescription("Loading").fetchSemanticsNodes().isNotEmpty()

        painter.complete(ColorPainter(Color.Red))
        rule.waitUntil(timeoutMillis = 5000) {
            rule.onAllNodesWithContentDescription("Image").fetchSemanticsNodes().isNotEmpty()
        }
    }

    /** Verifies that a painter projector transitions from loading to failure. */
    @Test
    fun painterProjector_TransitionsFromLoadingToFailure() {
        // Arrange
        val failed = ImageInteractor(painter = ColorPainter(Color.Red), contentDescription = "Failed")
        val interactor = AsyncPainterInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { null },
            failedImage = failed
        )

        // Act
        rule.setContent { AsyncPainterProjector(interactor).Projection() }

        // Assert
        rule.waitUntil(timeoutMillis = 5000) {
            rule.onAllNodesWithContentDescription("Failed").fetchSemanticsNodes().isNotEmpty()
        }
    }

    /** Verifies that a bitmap projector transitions to failure when no bytes are returned. */
    @Test
    fun bitmapProjector_TransitionsFromLoadingToFailure() {
        // Arrange
        val failed = ImageInteractor(painter = ColorPainter(Color.Red), contentDescription = "Failed")
        val interactor = AsyncBitmapInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { null },
            failedImage = failed
        )

        // Act
        rule.setContent { AsyncBitmapProjector(interactor).Projection() }

        // Assert
        rule.waitUntil(timeoutMillis = 5000) {
            rule.onAllNodesWithContentDescription("Failed").fetchSemanticsNodes().isNotEmpty()
        }
    }
}
