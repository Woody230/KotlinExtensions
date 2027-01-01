package com.bselzer.ktx.compose.ui.layout.image

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.async.AsyncBitmapInteractor
import com.bselzer.ktx.compose.ui.layout.image.async.AsyncImagePresenter
import com.bselzer.ktx.compose.ui.layout.image.async.AsyncImageResult
import com.bselzer.ktx.compose.ui.layout.image.async.AsyncImageStateInteractor
import com.bselzer.ktx.compose.ui.layout.image.async.AsyncPainterInteractor
import com.bselzer.ktx.compose.ui.layout.progress.indicator.CircularIndicatorPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class AsyncImageTests {
    /** Verifies the async image result sealed hierarchy. */
    @Test
    fun result_States() {
        // Arrange
        val painter = ColorPainter(Color.Red)

        // Act
        val success = AsyncImageResult.Success(painter)

        // Assert
        assertEquals(AsyncImageResult.Loading, AsyncImageResult.Loading)
        assertEquals(AsyncImageResult.Failed, AsyncImageResult.Failed)
        assertEquals(painter, success.painter)
    }

    /** Verifies that an async state interactor exposes its state and content description. */
    @Test
    fun stateInteractor_ExposesState() {
        // Arrange
        val state = AsyncImageResult.Loading
        val interactor = AsyncImageStateInteractor(
            state = state,
            contentDescription = "Image"
        )

        // Act / Assert
        assertEquals(state, interactor.state)
        assertEquals("Image", interactor.contentDescription)
        assertNull(interactor.loadingImage)
        assertNull(interactor.loadingProgress)
        assertNull(interactor.failedImage)
    }

    /** Verifies that bitmap and painter interactors expose their image provider. */
    @Test
    fun bitmapAndPainterInteractors() {
        // Arrange
        val bitmap = AsyncBitmapInteractor(
            url = "https://example.com/image",
            contentDescription = "Bitmap",
            getImage = { bytes -> bytes.encodeToByteArray() }
        )
        val painter = AsyncPainterInteractor(
            url = "https://example.com/painter",
            contentDescription = "Painter",
            getImage = { ColorPainter(Color.Blue) }
        )

        // Act / Assert
        assertEquals("https://example.com/image", bitmap.url)
        assertEquals("Bitmap", bitmap.contentDescription)
        assertEquals("https://example.com/painter", painter.url)
        assertEquals("Painter", painter.contentDescription)
    }

    /** Verifies that async image presenters merge images and progress presenters. */
    @Test
    fun presenter_Merge() {
        // Arrange
        val first = AsyncImagePresenter()
        val second = AsyncImagePresenter(
            image = ImagePresenter(alpha = 0.5f),
            progress = CircularIndicatorPresenter(strokeWidth = androidx.compose.ui.unit.Dp.Hairline)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(0.5f, result.image.alpha)
        assertEquals(androidx.compose.ui.unit.Dp.Hairline, result.progress.strokeWidth)
    }
}
