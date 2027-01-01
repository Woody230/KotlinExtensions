package com.bselzer.ktx.intent.browser

import com.bselzer.ktx.intent.assumeDesktopSupports
import org.junit.Test
import java.awt.Desktop
import kotlin.test.assertTrue

class BrowserTests {
    /** Verifies that a URI opens in the desktop browser when one is available. */
    @Test
    fun open() {
        // Arrange
        assumeDesktopSupports(Desktop.Action.BROWSE)

        // Act
        val opened = Browser.open("https://google.com")

        // Assert
        assertTrue(opened)
    }
}
