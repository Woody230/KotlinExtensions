package com.bselzer.ktx.compose.ui.layout.modifier.presentable

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ModifierTests {
    /** Verifies the PreferredHeight constructors and default instance. */
    @Test
    fun preferredHeight_Constructors() {
        // Act
        val bounds = PreferredHeight(min = 1.dp, max = 2.dp)
        val fixed = PreferredHeight(size = 3.dp)

        // Assert
        assertEquals(1.dp, bounds.min)
        assertEquals(2.dp, bounds.max)
        assertEquals(3.dp, fixed.min)
        assertEquals(3.dp, fixed.max)
        assertEquals(PreferredHeight(), PreferredHeight.Default)
    }

    /** Verifies the RequiredHeight constructors. */
    @Test
    fun requiredHeight_Constructors() {
        // Act
        val bounds = RequiredHeight(min = 1.dp, max = 2.dp)
        val fixed = RequiredHeight(size = 3.dp)

        // Assert
        assertEquals(1.dp, bounds.min)
        assertEquals(2.dp, bounds.max)
        assertEquals(3.dp, fixed.min)
        assertEquals(3.dp, fixed.max)
    }

    /** Verifies the filled and wrapped height defaults. */
    @Test
    fun heightConstraints_Defaults() {
        // Act
        val filled = FilledHeight()
        val wrapped = WrappedHeight()
        val min = DefaultMinHeight(4.dp)

        // Assert
        assertEquals(1f, filled.fraction)
        assertEquals(Alignment.CenterVertically, wrapped.align)
        assertFalse(wrapped.unbounded)
        assertEquals(4.dp, min.min)
    }

    /** Verifies the PreferredWidth and RequiredWidth constructors. */
    @Test
    fun widthConstraints_Constructors() {
        // Act
        val preferred = PreferredWidth(size = 3.dp)
        val required = RequiredWidth(size = 4.dp)

        // Assert
        assertEquals(3.dp, preferred.min)
        assertEquals(3.dp, preferred.max)
        assertEquals(4.dp, required.min)
        assertEquals(4.dp, required.max)
    }

    /** Verifies the filled and wrapped width defaults. */
    @Test
    fun widthConstraints_Defaults() {
        // Act
        val filled = FilledWidth()
        val wrapped = WrappedWidth()
        val min = DefaultMinWidth(4.dp)

        // Assert
        assertEquals(1f, filled.fraction)
        assertEquals(Alignment.CenterHorizontally, wrapped.align)
        assertFalse(wrapped.unbounded)
        assertEquals(4.dp, min.min)
    }

    /** Verifies the modular size presets and constructors. */
    @Test
    fun modularSize_PresetsAndConstructors() {
        // Act
        val explicit = ModularSize(width = 1.dp, height = 2.dp)
        val fill = ModularSize.FillSize
        val wrap = ModularSize.WrapSize

        // Assert
        assertEquals(PreferredWidth(1.dp), explicit.width)
        assertEquals(PreferredHeight(2.dp), explicit.height)
        assertTrue(fill.width is FilledWidth)
        assertTrue(fill.height is FilledHeight)
        assertTrue(wrap.width is WrappedWidth)
        assertTrue(wrap.height is WrappedHeight)
        assertEquals(ModularSize.Default, ModularSize())
    }

    /** Verifies the modular padding constructors. */
    @Test
    fun modularPadding_Constructors() {
        // Act
        val all = ModularPadding(all = 1.dp)
        val horizontal = ModularPadding(horizontal = 2.dp)
        val vertical = ModularPadding(vertical = 3.dp)
        val absolute = ModularPadding(all = 4.dp, type = PaddingType.ABSOLUTE)

        // Assert
        assertEquals(1.dp, all.start)
        assertEquals(1.dp, all.top)
        assertEquals(1.dp, all.end)
        assertEquals(1.dp, all.bottom)
        assertEquals(PaddingType.RELATIVE, all.type)
        assertEquals(2.dp, horizontal.start)
        assertEquals(2.dp, horizontal.end)
        assertEquals(0.dp, horizontal.top)
        assertEquals(3.dp, vertical.top)
        assertEquals(3.dp, vertical.bottom)
        assertEquals(0.dp, vertical.start)
        assertEquals(PaddingType.ABSOLUTE, absolute.type)
        assertEquals(ModularPadding(), ModularPadding.Default)
    }

    /** Verifies the modular offset defaults and custom values. */
    @Test
    fun modularOffset_Defaults() {
        // Act
        val default = ModularOffset()
        val custom = ModularOffset(x = 1.dp, y = 2.dp, type = OffsetType.ABSOLUTE)

        // Assert
        assertEquals(0.dp, default.x)
        assertEquals(0.dp, default.y)
        assertEquals(OffsetType.RELATIVE, default.type)
        assertEquals(1.dp, custom.x)
        assertEquals(2.dp, custom.y)
        assertEquals(OffsetType.ABSOLUTE, custom.type)
    }
}
