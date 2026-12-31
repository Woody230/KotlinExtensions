package com.bselzer.ktx.compose.ui.layout.preference.text

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class TextPreferencePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that text preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = TextPreferencePresenter(
            image = ImagePresenter(alpha = 0.5f),
            title = TextPresenter(maxLines = 1),
            subtitle = TextPresenter(maxLines = 2)
        )
        val second = TextPreferencePresenter(
            title = TextPresenter(maxLines = 3),
            subtitle = TextPresenter(maxLines = 4)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(0.5f, result.image.alpha)
        assertEquals(3, result.title.maxLines)
        assertEquals(4, result.subtitle.maxLines)
    }

    /** Verifies that text preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(TextPreferencePresenter.Default, TextPreferencePresenter())
    }

    /** Verifies that the localized presenter uses image and description defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: TextPreferencePresenter? = null
        var expectedTitleStyle: TextStyle? = null
        var expectedSubtitleStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTitleStyle = MaterialTheme.typography.subtitle1
                expectedSubtitleStyle = MaterialTheme.typography.subtitle2
                localized = TextPreferencePresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ContentScale.FillBounds, result.image.contentScale)
        assertEquals(ModularSize(48.dp, 48.dp), result.image.modifier)
        assertEquals(FontWeight.Bold, result.title.fontWeight)
        assertEquals(TextOverflow.Visible, result.title.overflow)
        assertEquals(expectedTitleStyle, result.title.textStyle)
        assertEquals(TextOverflow.Ellipsis, result.subtitle.overflow)
        assertEquals(expectedSubtitleStyle, result.subtitle.textStyle)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: TextPreferencePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TextPreferencePresenter(
                    image = ImagePresenter(alpha = 0.5f),
                    title = TextPresenter(
                        fontWeight = FontWeight.Normal,
                        maxLines = 2
                    ),
                    subtitle = TextPresenter(
                        overflow = TextOverflow.Visible,
                        maxLines = 3
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(0.5f, result.image.alpha)
        assertEquals(ContentScale.FillBounds, result.image.contentScale)
        assertEquals(FontWeight.Normal, result.title.fontWeight)
        assertEquals(2, result.title.maxLines)
        assertEquals(TextOverflow.Visible, result.subtitle.overflow)
        assertEquals(3, result.subtitle.maxLines)
    }
}
