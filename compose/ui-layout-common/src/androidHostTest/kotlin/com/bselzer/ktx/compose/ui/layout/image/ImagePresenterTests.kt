package com.bselzer.ktx.compose.ui.layout.image

import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class ImagePresenterTests {
    @get:Rule
    val rule = createComposeRule()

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

    /** Verifies that the localized image uses center-fit defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: ImagePresenter? = null

        // Act
        rule.setContent {
            localized = ImagePresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Alignment.Center, result.alignment)
        assertEquals(ContentScale.Fit, result.contentScale)
        assertEquals(DefaultAlpha, result.alpha)
        assertNull(result.colorFilter)
    }

    /** Verifies that explicit image fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: ImagePresenter? = null
        val colorFilter = ColorFilter.tint(Color.Red)

        // Act
        rule.setContent {
            localized = ImagePresenter(
                alignment = Alignment.BottomEnd,
                contentScale = ContentScale.Crop,
                alpha = 0.5f,
                colorFilter = colorFilter
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Alignment.BottomEnd, result.alignment)
        assertEquals(ContentScale.Crop, result.contentScale)
        assertEquals(0.5f, result.alpha)
        assertSame(colorFilter, result.colorFilter)
    }
}
