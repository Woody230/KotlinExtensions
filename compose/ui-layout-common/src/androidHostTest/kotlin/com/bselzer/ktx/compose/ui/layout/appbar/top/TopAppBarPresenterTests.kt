package com.bselzer.ktx.compose.ui.layout.appbar.top

import androidx.compose.material.AppBarDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material.primarySurface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.appbar.action.ActionPolicy
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class TopAppBarPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that top app bar presenters merge explicit values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = TopAppBarPresenter(
            title = TextPresenter(maxLines = 1),
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
            backgroundColor = Color.Red,
            elevation = 2.dp
        )
        val second = TopAppBarPresenter(
            title = TextPresenter(maxLines = 3),
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Blue)),
            actionPolicy = CustomActionPolicy,
            contentColor = Color.Yellow,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.title.maxLines)
        assertEquals(Color.Blue, result.icon.icon.tint)
        assertSame(CustomActionPolicy, result.actionPolicy)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(6.dp, result.elevation)
    }

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: TopAppBarPresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null
        var expectedTitleStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                val background = MaterialTheme.colors.primarySurface
                localized = TopAppBarPresenter().localized()
                expectedBackground = background
                expectedContent = contentColorFor(background)
                expectedTitleStyle = MaterialTheme.typography.h6
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(FontWeight.Bold, result.title.fontWeight)
        assertEquals(2, result.title.maxLines)
        assertEquals(expectedTitleStyle, result.title.textStyle)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertEquals(AppBarDefaults.TopAppBarElevation, result.elevation)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: TopAppBarPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TopAppBarPresenter(
                    title = TextPresenter(fontWeight = FontWeight.Normal, maxLines = 4),
                    icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
                    actionPolicy = CustomActionPolicy,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    elevation = 2.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(FontWeight.Normal, result.title.fontWeight)
        assertEquals(4, result.title.maxLines)
        assertEquals(Color.Red, result.icon.icon.tint)
        assertSame(CustomActionPolicy, result.actionPolicy)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(2.dp, result.elevation)
    }

    private object CustomActionPolicy : ActionPolicy {
        override val maxActions: Int
            @Composable get() = 7
    }
}
