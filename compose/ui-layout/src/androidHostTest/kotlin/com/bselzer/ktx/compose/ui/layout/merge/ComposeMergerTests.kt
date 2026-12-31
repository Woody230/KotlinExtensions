package com.bselzer.ktx.compose.ui.layout.merge

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class ComposeMergerTests {
    /** Verifies that every merger exposes a default that is recognized as the default. */
    @Test
    fun defaults_AreRecognizedAsDefault() {
        // Act / Assert
        assertMerger(ComposeMerger.alignment)
        assertMerger(ComposeMerger.borderStroke)
        assertMerger(ComposeMerger.buttonColors)
        assertMerger(ComposeMerger.buttonElevation)
        assertMerger(ComposeMerger.checkboxColors)
        assertMerger(ComposeMerger.colorFilter)
        assertMerger(ComposeMerger.color)
        assertMerger(ComposeMerger.contentScale)
        assertMerger(ComposeMerger.dp)
        assertMerger(ComposeMerger.dpOffset)
        assertMerger(ComposeMerger.flingBehavior)
        assertMerger(ComposeMerger.floatingActionButtonElevation)
        assertTrue(ComposeMerger.float.isDefault(ComposeMerger.float.default))
        assertMerger(ComposeMerger.horizontalAlignment)
        assertMerger(ComposeMerger.horizontalArrangement)
        assertMerger(ComposeMerger.indication)
        assertMerger(ComposeMerger.int)
        assertMerger(ComposeMerger.layoutOrientation)
        assertMerger(ComposeMerger.paddingValues)
        assertMerger(ComposeMerger.radioButtonColors)
        assertMerger(ComposeMerger.role)
        assertMerger(ComposeMerger.shape)
        assertMerger(ComposeMerger.switchColors)
        assertMerger(ComposeMerger.textFieldColors)
        assertMerger(ComposeMerger.textUnit)
        assertMerger(ComposeMerger.triState)
        assertMerger(ComposeMerger.verticalAlignment)
        assertMerger(ComposeMerger.verticalArrangement)
        assertMerger(ComposeMerger.visualTransformation)
    }

    private fun <T> assertMerger(merger: ComponentMerger<T>) {
        assertTrue(merger.isDefault(merger.default))
        assertEquals(merger.default, merger.safeMerge(merger.default, merger.default))
        assertEquals(merger.default, merger.nullMerge(merger.default, merger.default))
    }
}
