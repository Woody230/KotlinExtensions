package com.bselzer.ktx.compose.ui.layout.iconbutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class IconButtonPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that localization preserves the icon button presenter unchanged. */
    @Test
    fun localized_PreservesPresenter() {
        // Arrange
        val presenter = IconButtonPresenter(icon = IconPresenter(tint = Color.Red))
        var localized: IconButtonPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = presenter.localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertSame(presenter, assertNotNull(localized))
    }
}
