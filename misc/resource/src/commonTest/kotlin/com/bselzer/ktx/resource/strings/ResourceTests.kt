package com.bselzer.ktx.resource.strings

import com.bselzer.ktx.resource.KtxResources
import kotlin.test.Test
import kotlin.test.assertEquals

class ResourceTests {
    /** Verifies that true maps to the enabled string resource. */
    @Test
    fun stringResource_WithTrue_ReturnsEnabled() {
        // Act / Assert
        assertEquals(KtxResources.strings.enabled, true.stringResource())
    }

    /** Verifies that false maps to the disabled string resource. */
    @Test
    fun stringResource_WithFalse_ReturnsDisabled() {
        // Act / Assert
        assertEquals(KtxResources.strings.disabled, false.stringResource())
    }

    /** Verifies that null maps to the disabled string resource. */
    @Test
    fun stringResource_WithNull_ReturnsDisabled() {
        // Act / Assert
        assertEquals(KtxResources.strings.disabled, (null as Boolean?).stringResource())
    }
}
