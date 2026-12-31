package com.bselzer.ktx.compose.ui.layout.preference.section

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
class PreferenceSectionPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that preference section presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = PreferenceSectionPresenter(
            image = ImagePresenter(alpha = 0.5f),
            title = TextPresenter(maxLines = 1)
        )
        val second = PreferenceSectionPresenter(
            image = ImagePresenter(alpha = 0.25f),
            title = TextPresenter(maxLines = 3)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(0.25f, result.image.alpha)
        assertEquals(3, result.title.maxLines)
    }

    /** Verifies that preference section presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(PreferenceSectionPresenter.Default, PreferenceSectionPresenter())
    }

    /** Verifies that the localized presenter uses image and title defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: PreferenceSectionPresenter? = null
        var expectedTitleStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTitleStyle = MaterialTheme.typography.subtitle1
                localized = PreferenceSectionPresenter().localized()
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
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: PreferenceSectionPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = PreferenceSectionPresenter(
                    image = ImagePresenter(alpha = 0.5f),
                    title = TextPresenter(
                        fontWeight = FontWeight.Normal,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2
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
        assertEquals(TextOverflow.Ellipsis, result.title.overflow)
        assertEquals(2, result.title.maxLines)
    }
}
