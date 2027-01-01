package com.bselzer.ktx.intent

import org.junit.Assume.assumeFalse
import org.junit.Assume.assumeTrue
import java.awt.Desktop
import java.awt.GraphicsEnvironment

/**
 * Skips the test when the environment is headless or cannot perform the desktop [action].
 */
internal fun assumeDesktopSupports(action: Desktop.Action) {
    assumeFalse(GraphicsEnvironment.isHeadless())
    assumeTrue(Desktop.isDesktopSupported())
    assumeTrue(Desktop.getDesktop().isSupported(action))
}
