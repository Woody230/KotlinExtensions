package com.bselzer.ktx.resource.assets

import dev.icerock.moko.resources.AssetResource
import kotlin.test.Test
import kotlin.test.assertEquals

class AssetReaderTests {
    /** Verifies that an asset resource reads its text from the classpath. */
    @Test
    fun readText_ReadsResourceContent() {
        // Arrange
        val classLoader = AssetReaderTests::class.java.classLoader!!
        val resource = AssetResource(
            resourcesClassLoader = classLoader,
            originalPath = "asset.txt",
            path = "asset.txt"
        )

        // Act
        val content = with(AssetReader) { resource.readText() }

        // Assert
        assertEquals("Hello, Asset!", content)
    }
}
