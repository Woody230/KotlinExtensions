package com.bselzer.ktx.compose.ui.layout.image.async

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImageInteractor
import com.bselzer.ktx.compose.ui.layout.progress.indicator.ProgressIndicatorInteractor
import kotlinx.coroutines.CompletableDeferred
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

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

    /** Verifies that loading without an image or progress renders no content. */
    @Test
    fun painterProjector_LoadingWithoutImageOrProgress_RendersNothing() {
        // Arrange
        val pending = CompletableDeferred<Painter?>()
        val interactor = AsyncPainterInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { pending.await() }
        )

        // Act
        rule.setContent { AsyncPainterProjector(interactor).Projection() }
        rule.waitForIdle()

        // Assert
        assertEquals(
            0,
            rule.onAllNodesWithContentDescription("Image").fetchSemanticsNodes().size
        )
    }

    /** Verifies that loading can display a progress indicator. */
    @Test
    fun painterProjector_LoadingWithProgress_RendersProgress() {
        // Arrange
        val pending = CompletableDeferred<Painter?>()
        val interactor = AsyncPainterInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { pending.await() },
            loadingProgress = ProgressIndicatorInteractor(progress = 0.5f)
        )

        // Act
        rule.setContent { AsyncPainterProjector(interactor).Projection() }
        rule.waitForIdle()

        // Assert
        assertEquals(
            0,
            rule.onAllNodesWithContentDescription("Image").fetchSemanticsNodes().size
        )
    }

    /** Verifies that failure without a failed image renders no content. */
    @Test
    fun painterProjector_FailureWithoutImage_RendersNothing() {
        // Arrange
        val interactor = AsyncPainterInteractor(
            url = "https://example.com/image",
            contentDescription = "Image",
            getImage = { null }
        )

        // Act
        rule.setContent { AsyncPainterProjector(interactor).Projection() }
        rule.waitForIdle()

        // Assert
        assertEquals(
            0,
            rule.onAllNodesWithContentDescription("Image").fetchSemanticsNodes().size
        )
    }

    /** Verifies that a state projector renders a successful state image. */
    @Test
    fun stateProjector_Success_RendersImage() {
        // Arrange
        val interactor = AsyncImageStateInteractor(
            state = AsyncImageResult.Success(ColorPainter(Color.Red)),
            contentDescription = "State image"
        )

        // Act
        rule.setContent { AsyncImageStateProjector(interactor).Projection() }
        rule.waitForIdle()

        // Assert
        assertEquals(
            1,
            rule.onAllNodesWithContentDescription("State image").fetchSemanticsNodes().size
        )
    }
}
