package com.bselzer.ktx.compose.ui.layout.dropdown.menu

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DropdownMenuPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized dropdown menu uses a zero offset. */
    @Test
    fun localized_UsesZeroOffset() {
        // Arrange
        var localized: DropdownMenuPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DropdownMenuPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(DpOffset.Zero, result.offset)
        assertEquals(IconButtonPresenter.Default, result.icon)
    }

    /** Verifies that explicit dropdown menu fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: DropdownMenuPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DropdownMenuPresenter(
                    offset = DpOffset(4.dp, 8.dp),
                    icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red))
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(DpOffset(4.dp, 8.dp), result.offset)
        assertEquals(Color.Red, result.icon.icon.tint)
    }
}
