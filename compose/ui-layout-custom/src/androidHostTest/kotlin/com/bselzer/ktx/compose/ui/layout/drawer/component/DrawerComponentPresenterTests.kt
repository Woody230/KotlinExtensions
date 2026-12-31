package com.bselzer.ktx.compose.ui.layout.drawer.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.DefaultMinHeight
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.row.RowPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DrawerComponentPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized drawer component uses spacing and text defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: DrawerComponentPresenter? = null
        var expectedTextStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTextStyle = MaterialTheme.typography.body2
                localized = DrawerComponentPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 8.dp) then ModularSize(height = DefaultMinHeight(48.dp)),
            result.container.modifier
        )
        assertEquals(Arrangement.spacedBy(32.dp), result.container.horizontalArrangement)
        assertEquals(Alignment.CenterVertically, result.container.verticalAlignment)
        assertEquals(FontWeight.Bold, result.text.fontWeight)
        assertEquals(1, result.text.maxLines)
        assertEquals(TextOverflow.Ellipsis, result.text.overflow)
        assertEquals(expectedTextStyle, result.text.textStyle)
    }

    /** Verifies that explicit drawer component fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: DrawerComponentPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DrawerComponentPresenter(
                    container = RowPresenter(horizontalArrangement = Arrangement.Center),
                    text = TextPresenter(
                        fontWeight = FontWeight.Normal,
                        maxLines = 2,
                        overflow = TextOverflow.Visible
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Arrangement.Center, result.container.horizontalArrangement)
        assertEquals(Alignment.CenterVertically, result.container.verticalAlignment)
        assertEquals(FontWeight.Normal, result.text.fontWeight)
        assertEquals(2, result.text.maxLines)
        assertEquals(TextOverflow.Visible, result.text.overflow)
    }
}
