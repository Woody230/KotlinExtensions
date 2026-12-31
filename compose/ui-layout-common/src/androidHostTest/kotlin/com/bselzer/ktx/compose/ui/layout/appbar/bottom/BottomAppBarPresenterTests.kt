package com.bselzer.ktx.compose.ui.layout.appbar.bottom

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.AppBarDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material.primarySurface
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class BottomAppBarPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that bottom app bar presenters merge explicit values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = BottomAppBarPresenter(
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
            backgroundColor = Color.Red,
            elevation = 2.dp,
            contentPadding = PaddingValues(1.dp),
            cutoutShape = RectangleShape
        )
        val second = BottomAppBarPresenter(
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Blue)),
            contentPadding = PaddingValues(2.dp),
            cutoutShape = CircleShape,
            contentColor = Color.Yellow,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Blue, result.icon.icon.tint)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(6.dp, result.elevation)
        assertEquals(2.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
        assertEquals(CircleShape, result.cutoutShape)
    }

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: BottomAppBarPresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null
        var expectedPadding: PaddingValues? = null

        // Act
        rule.setContent {
            MaterialTheme {
                val background = MaterialTheme.colors.primarySurface
                localized = BottomAppBarPresenter().localized()
                expectedBackground = background
                expectedContent = contentColorFor(background)
                expectedPadding = AppBarDefaults.ContentPadding
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertEquals(AppBarDefaults.BottomAppBarElevation, result.elevation)
        assertEquals(expectedPadding, result.contentPadding)
        assertNull(result.cutoutShape)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: BottomAppBarPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = BottomAppBarPresenter(
                    icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    elevation = 2.dp,
                    contentPadding = PaddingValues(1.dp),
                    cutoutShape = CircleShape
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.icon.icon.tint)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(2.dp, result.elevation)
        assertEquals(1.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
        assertEquals(CircleShape, result.cutoutShape)
    }
}
