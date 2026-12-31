package com.bselzer.ktx.compose.ui.layout.drawer.header

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DrawerHeaderPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized drawer header uses padding and spacing defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: DrawerHeaderPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DrawerHeaderPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 16.dp),
            result.container.modifier
        )
        assertEquals(Arrangement.spacedBy(8.dp), result.container.verticalArrangement)
    }

    /** Verifies that explicit drawer header fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: DrawerHeaderPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DrawerHeaderPresenter(
                    container = ColumnPresenter(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Arrangement.Center, result.container.verticalArrangement)
        assertEquals(Alignment.CenterHorizontally, result.container.horizontalAlignment)
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 16.dp),
            result.container.modifier
        )
    }
}
