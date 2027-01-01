package com.bselzer.ktx.compose.ui.layout.preference

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class PreferencePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized presenter applies the preference image defaults. */
    @Test
    fun localized_UsesDefaultImagePresenter() {
        // Arrange
        var localized: PreferencePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = PreferencePresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ContentScale.FillBounds, result.image.contentScale)
        assertEquals(ModularSize(48.dp, 48.dp), result.image.modifier)
        assertEquals(DescriptionPresenter.Default, result.description)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: PreferencePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = PreferencePresenter(
                    image = ImagePresenter(contentScale = ContentScale.Crop, alpha = 0.5f),
                    description = DescriptionPresenter(title = TextPresenter(maxLines = 3))
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ContentScale.Crop, result.image.contentScale)
        assertEquals(0.5f, result.image.alpha)
        assertEquals(ModularSize(48.dp, 48.dp), result.image.modifier)
        assertEquals(3, result.description.title.maxLines)
    }
}
