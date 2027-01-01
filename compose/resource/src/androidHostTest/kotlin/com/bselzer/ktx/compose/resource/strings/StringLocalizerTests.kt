package com.bselzer.ktx.compose.resource.strings

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.resource.KtxResources
import dev.icerock.moko.resources.desc.RawStringDesc
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class StringLocalizerTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that raw string descriptions localize to their text. */
    @Test
    fun rawStringDesc_LocalizesText() {
        // Arrange
        var localized: String? = null

        // Act
        rule.setContent {
            localized = RawStringDesc("Foo").toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Foo", localized)
    }

    /** Verifies that string resources localize through the system localizer. */
    @Test
    fun stringResource_LocalizesResource() {
        // Arrange
        var localized: String? = null

        // Act
        rule.setContent {
            localized = KtxResources.strings.ok.toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(localized)
        assertEquals("Ok", localized)
    }
}
