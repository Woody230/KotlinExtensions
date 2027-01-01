package com.bselzer.ktx.compose.aboutlibraries.ui.layout

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.badge.BadgePresenter
import com.bselzer.ktx.compose.ui.layout.badgetext.BadgeTextPresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class LibraryPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized presenter uses theme typography and fill-width defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: LibraryPresenter? = null
        var expectedDialogBodyStyle: TextStyle? = null
        var expectedTitleStyle: TextStyle? = null
        var expectedSubtitleStyle: TextStyle? = null
        var expectedBadgeStyle: TextStyle? = null
        var expectedBadgeColor: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = LibraryPresenter().localized()
                expectedDialogBodyStyle = MaterialTheme.typography.body1
                expectedTitleStyle = MaterialTheme.typography.h6
                expectedSubtitleStyle = MaterialTheme.typography.subtitle1
                expectedBadgeStyle = MaterialTheme.typography.subtitle2
                expectedBadgeColor = MaterialTheme.colors.primary
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ModularSize.FillWidth, result.modifier)
        assertEquals(expectedDialogBodyStyle, result.dialogBody.textStyle)
        assertEquals(1, result.title.maxLines)
        assertEquals(TextOverflow.Ellipsis, result.title.overflow)
        assertEquals(expectedTitleStyle, result.title.textStyle)
        assertEquals(1, result.subtitle.maxLines)
        assertEquals(TextOverflow.Ellipsis, result.subtitle.overflow)
        assertEquals(expectedSubtitleStyle, result.subtitle.textStyle)
        assertEquals(expectedBadgeColor, result.badge.badge.backgroundColor)
        assertEquals(expectedBadgeStyle, result.badge.text.textStyle)
    }

    /** Verifies that explicit presenter fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: LibraryPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = LibraryPresenter(
                    modifier = ModularSize(10.dp, 10.dp),
                    dialogBody = TextPresenter(maxLines = 2),
                    title = TextPresenter(maxLines = 2, overflow = TextOverflow.Visible),
                    subtitle = TextPresenter(maxLines = 3),
                    badge = BadgeTextPresenter(
                        badge = BadgePresenter(backgroundColor = Color.Red)
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ModularSize(10.dp, 10.dp), result.modifier)
        assertEquals(2, result.dialogBody.maxLines)
        assertEquals(2, result.title.maxLines)
        assertEquals(TextOverflow.Visible, result.title.overflow)
        assertEquals(3, result.subtitle.maxLines)
        assertEquals(Color.Red, result.badge.badge.backgroundColor)
    }
}
