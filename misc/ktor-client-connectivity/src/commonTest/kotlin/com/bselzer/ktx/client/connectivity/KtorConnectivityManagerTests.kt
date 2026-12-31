package com.bselzer.ktx.client.connectivity

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.respondBadRequest
import io.ktor.client.plugins.HttpTimeoutConfig
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class KtorConnectivityManagerTests {
    /** Verifies that a successful HEAD request reports an active connection. */
    @Test
    fun isActive_SuccessfulRequest_ReturnsTrue() = runTest {
        // Arrange
        var method: HttpMethod? = null
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { request ->
                    method = request.method
                    respond(content = "", status = HttpStatusCode.NoContent)
                }
            }
        }
        val manager = KtorConnectivityManager(
            configuration = ConnectivityConfiguration(statusValidation = true),
            httpClient = client
        )

        // Act
        val result = manager.isActive()

        // Assert
        assertTrue(result)
        assertEquals(HttpMethod.Head, method)
        client.close()
    }

    /** Verifies that a bad status is accepted when status validation is disabled. */
    @Test
    fun isActive_WithStatusValidationDisabled_IgnoresBadStatus() = runTest {
        // Arrange
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { respondBadRequest() }
            }
        }
        val manager = KtorConnectivityManager(
            configuration = ConnectivityConfiguration(statusValidation = false),
            httpClient = client
        )

        // Act
        val result = manager.isActive()

        // Assert
        assertTrue(result)
        client.close()
    }

    /** Verifies that a bad status fails when status validation is enabled. */
    @Test
    fun isActive_WithStatusValidationEnabled_RejectsBadStatus() = runTest {
        // Arrange
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { respondBadRequest() }
            }
        }
        val manager = KtorConnectivityManager(
            configuration = ConnectivityConfiguration(statusValidation = true),
            httpClient = client
        )

        // Act
        val result = manager.isActive()

        // Assert
        assertFalse(result)
        client.close()
    }

    /** Verifies that a timed out request reports an inactive connection. */
    @Test
    fun isActive_WhenRequestTimesOut_ReturnsFalse() = runTest {
        // Arrange
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { awaitCancellation() }
            }
        }
        val manager = KtorConnectivityManager(
            configuration = ConnectivityConfiguration(
                timeout = HttpTimeoutConfig(requestTimeoutMillis = 1)
            ),
            httpClient = client
        )

        // Act
        val result = manager.isActive()

        // Assert
        assertFalse(result)
        client.close()
    }

    /** Verifies that a failed request reports an inactive connection. */
    @Test
    fun isActive_WhenRequestFails_ReturnsFalse() = runTest {
        // Arrange
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { throw IllegalStateException("offline") }
            }
        }
        val manager = KtorConnectivityManager(httpClient = client)

        // Act
        val result = manager.isActive()

        // Assert
        assertFalse(result)
        client.close()
    }
}
