package com.bselzer.ktx.compose.ui.layout.drawer.modal

import androidx.compose.material.DrawerDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.divider.DividerPresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class ModalDrawerPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized presenter uses theme and drawer defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: ModalDrawerPresenter? = null
        var expectedShape: Shape? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null
        var expectedScrim: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = ModalDrawerPresenter().localized()
                expectedShape = MaterialTheme.shapes.large
                expectedBackground = MaterialTheme.colors.surface
                expectedContent = contentColorFor(MaterialTheme.colors.surface)
                expectedScrim = DrawerDefaults.scrimColor
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedShape, result.shape)
        assertEquals(DrawerDefaults.Elevation, result.elevation)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertEquals(expectedScrim, result.scrimColor)
        assertEquals(
            ModularPadding(vertical = 16.dp) then ModularSize.FillWidth,
            result.container.modifier
        )
        assertEquals(
            DividerPresenter(modifier = ModularPadding(vertical = 4.dp)),
            result.container.divider
        )
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: ModalDrawerPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = ModalDrawerPresenter(
                    shape = RectangleShape,
                    elevation = 3.dp,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    scrimColor = Color.Green
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(RectangleShape, result.shape)
        assertEquals(3.dp, result.elevation)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(Color.Green, result.scrimColor)
    }
}
