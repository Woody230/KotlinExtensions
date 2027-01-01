package com.bselzer.ktx.compose.ui.layout.drawer.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class DrawerSectionPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized drawer section uses padding and title defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: DrawerSectionPresenter? = null
        var expectedTextStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTextStyle = MaterialTheme.typography.body2
                localized = DrawerSectionPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 8.dp),
            result.container.modifier
        )
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 16.dp),
            result.title.modifier
        )
        assertEquals(1, result.title.maxLines)
        assertEquals(TextOverflow.Ellipsis, result.title.overflow)
        assertEquals(expectedTextStyle, result.title.textStyle)
    }

    /** Verifies that explicit drawer section fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: DrawerSectionPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = DrawerSectionPresenter(
                    container = ColumnPresenter(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ),
                    title = TextPresenter(
                        maxLines = 2,
                        overflow = TextOverflow.Visible
                    )
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Arrangement.Center, result.container.verticalArrangement)
        assertEquals(Alignment.CenterHorizontally, result.container.horizontalAlignment)
        assertEquals(2, result.title.maxLines)
        assertEquals(TextOverflow.Visible, result.title.overflow)
        assertEquals(
            ModularSize.FillWidth then ModularPadding(horizontal = 16.dp),
            result.title.modifier
        )
    }
}
