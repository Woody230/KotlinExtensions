package com.bselzer.ktx.compose.ui.layout.image

import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ImagePresenterTests {
    /** Verifies that explicit image presenter values override defaults during merge. */
    @Test
    fun merge_WithExplicitValues_OverridesValues() {
        // Arrange
        val first = ImagePresenter(alpha = 0.5f)
        val second = ImagePresenter(
            alignment = Alignment.Center,
            contentScale = ContentScale.Fit,
            alpha = 0.8f
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Alignment.Center, result.alignment)
        assertEquals(ContentScale.Fit, result.contentScale)
        assertEquals(0.8f, result.alpha)
    }

    /** Verifies that default values in the other presenter keep existing values. */
    @Test
    fun merge_WithDefaults_KeepsExistingValues() {
        // Arrange
        val first = ImagePresenter(alpha = 0.5f)

        // Act
        val result = first.merge(ImagePresenter())

        // Assert
        assertEquals(0.5f, result.alpha)
    }
}
