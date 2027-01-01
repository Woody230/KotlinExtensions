package com.bselzer.ktx.intent.email

import com.bselzer.ktx.intent.assumeDesktopSupports
import org.junit.Before
import java.awt.Desktop
import kotlin.test.Test
import kotlin.test.assertTrue

class EmailerTests {
    @Before
    fun assumeDesktopMail() {
        assumeDesktopSupports(Desktop.Action.MAIL)
    }

    /** Verifies that a populated email opens in the desktop mail client when one is available. */
    @Test
    fun sendFull() {
        // Arrange
        val email = Email(
            to = listOf("foo@bar.com", "fizz@buzz.com"),
            cc = listOf("test@test.com"),
            bcc = listOf("bar@baz.com", "test@test.com"),
            subject = "This is a test subject.",
            body = "This is a test body."
        )

        // Act
        val sent = Emailer.send(email = email)

        // Assert
        assertTrue(sent)
    }

    /** Verifies that an empty email opens in the desktop mail client when one is available. */
    @Test
    fun sendEmpty() {
        // Arrange
        val email = Email(
            to = emptyList()
        )

        // Act
        val sent = Emailer.send(email = email)

        // Assert
        assertTrue(sent)
    }
}
