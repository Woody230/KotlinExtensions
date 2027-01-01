package com.bselzer.ktx.compose.ui.layout.image.async

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.progress.indicator.CircularIndicatorPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class AsyncImagePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized async image fills its container. */
    @Test
    fun localized_UsesFillSizeDefaults() {
        // Arrange
        var localized: AsyncImagePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = AsyncImagePresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ModularSize.FillSize, result.image.modifier)
        assertEquals(ModularSize.FillSize, result.progress.modifier)
    }

    /** Verifies that explicit async image fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: AsyncImagePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = AsyncImagePresenter(
                    image = ImagePresenter(
                        modifier = ModularSize(10.dp, 10.dp),
                        alpha = 0.5f
                    ),
                    progress = CircularIndicatorPresenter(
                        color = Color.Red,
                        strokeWidth = 3.dp
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ModularSize(10.dp, 10.dp), result.image.modifier)
        assertEquals(0.5f, result.image.alpha)
        assertEquals(ModularSize.FillSize, result.progress.modifier)
        assertEquals(Color.Red, result.progress.color)
        assertEquals(3.dp, result.progress.strokeWidth)
    }
}
