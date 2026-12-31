package com.bselzer.ktx.compose.ui.layout.icon

import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularPadding
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.ModularSize
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class IconPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized icon uses content colors and a 24 dp size. */
    @Test
    fun localized_UsesContentColorsAndDefaultSize() {
        // Arrange
        var localized: IconPresenter? = null
        var expectedTint: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTint = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
                localized = IconPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedTint, result.tint)
        assertEquals(ModularSize(24.dp, 24.dp), result.modifier)
    }

    /** Verifies that explicit icon fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: IconPresenter? = null
        val modifier = ModularPadding(all = 2.dp)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = IconPresenter(
                    modifier = modifier,
                    tint = Color.Red
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.tint)
        assertSame(modifier, result.modifier)
    }
}
