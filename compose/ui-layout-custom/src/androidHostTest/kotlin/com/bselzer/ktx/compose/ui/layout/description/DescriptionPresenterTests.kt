package com.bselzer.ktx.compose.ui.layout.description

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.divider.DividerPresenter
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DescriptionPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that description presenters merge container, title, and subtitle. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val first = DescriptionPresenter(
            container = ColumnPresenter(
                divider = DividerPresenter(color = Color.Red, thickness = 2.dp),
                prepend = TriState.TRUE,
                append = TriState.TRUE
            ),
            title = TextPresenter(maxLines = 1),
            subtitle = TextPresenter(maxLines = 2)
        )
        val second = DescriptionPresenter(
            container = ColumnPresenter(
                divider = DividerPresenter(color = Color.Blue),
                prepend = TriState.FALSE
            ),
            title = TextPresenter(maxLines = 3),
            subtitle = TextPresenter(maxLines = 4)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.title.maxLines)
        assertEquals(4, result.subtitle.maxLines)
        assertEquals(Color.Blue, result.container.divider.color)
        assertEquals(2.dp, result.container.divider.thickness)
        assertEquals(TriState.FALSE, result.container.prepend)
        assertEquals(TriState.TRUE, result.container.append)
    }

    /** Verifies that the localized presenter uses theme typography defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: DescriptionPresenter? = null
        var expectedTitleStyle: TextStyle? = null
        var expectedSubtitleStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DescriptionPresenter().localized()
                expectedTitleStyle = MaterialTheme.typography.subtitle1
                expectedSubtitleStyle = MaterialTheme.typography.subtitle2
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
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
        var localized: DescriptionPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DescriptionPresenter(
                    title = TextPresenter(
                        fontWeight = FontWeight.Normal,
                        overflow = TextOverflow.Ellipsis,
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
        assertEquals(FontWeight.Normal, result.title.fontWeight)
        assertEquals(TextOverflow.Ellipsis, result.title.overflow)
        assertEquals(2, result.title.maxLines)
        assertEquals(TextOverflow.Visible, result.subtitle.overflow)
        assertEquals(3, result.subtitle.maxLines)
    }
}
