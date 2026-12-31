package com.bselzer.ktx.compose.ui.layout

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.CheckboxColors
import androidx.compose.material.SwitchColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.badge.BadgePresenter
import com.bselzer.ktx.compose.ui.layout.box.BoxPresenter
import com.bselzer.ktx.compose.ui.layout.button.ButtonPresenter
import com.bselzer.ktx.compose.ui.layout.button.ButtonType
import com.bselzer.ktx.compose.ui.layout.card.CardPresenter
import com.bselzer.ktx.compose.ui.layout.checkbox.CheckboxPresenter
import com.bselzer.ktx.compose.ui.layout.column.ColumnPresenter
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.row.RowPresenter
import com.bselzer.ktx.compose.ui.layout.switch.SwitchPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import com.bselzer.ktx.compose.ui.layout.textbutton.TextButtonPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class CommonPresenterTests {
    /** Verifies that badge presenters merge colors. */
    @Test
    fun badgePresenter_Merge() {
        // Arrange
        val first = BadgePresenter(backgroundColor = Color.Red, contentColor = Color.Blue)
        val second = BadgePresenter(backgroundColor = Color.Green)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Green, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }

    /** Verifies that card presenters merge shape, colors, border, and elevation. */
    @Test
    fun cardPresenter_Merge() {
        // Arrange
        val border = BorderStroke(1.dp, Color.Red)
        val first = CardPresenter(shape = RectangleShape, backgroundColor = Color.Red, elevation = 2.dp, border = border)
        val second = CardPresenter(backgroundColor = Color.Blue, elevation = 4.dp)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Blue, result.backgroundColor)
        assertEquals(4.dp, result.elevation)
        assertEquals(RectangleShape, result.shape)
        assertEquals(border, result.border)
    }

    /** Verifies that card border can be overridden by an explicit border. */
    @Test
    fun cardPresenter_MergeBorder() {
        // Arrange
        val border = BorderStroke(2.dp, Color.Blue)
        val first = CardPresenter(border = BorderStroke(1.dp, Color.Red))
        val second = CardPresenter(border = border)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(border, result.border)
    }

    /** Verifies that column presenters merge tristate and arrangement values. */
    @Test
    fun columnPresenter_Merge() {
        // Arrange
        val first = ColumnPresenter(
            prepend = TriState.TRUE,
            append = TriState.FALSE,
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        val second = ColumnPresenter(prepend = TriState.FALSE, verticalArrangement = Arrangement.Bottom)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(TriState.FALSE, result.prepend)
        assertEquals(TriState.FALSE, result.append)
        assertEquals(Arrangement.Bottom, result.verticalArrangement)
        assertEquals(Alignment.CenterHorizontally, result.horizontalAlignment)
    }

    /** Verifies that row presenters merge tristate and arrangement values. */
    @Test
    fun rowPresenter_Merge() {
        // Arrange
        val first = RowPresenter(
            prepend = TriState.TRUE,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        )
        val second = RowPresenter(horizontalArrangement = Arrangement.End)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(TriState.TRUE, result.prepend)
        assertEquals(Arrangement.End, result.horizontalArrangement)
        assertEquals(Alignment.CenterVertically, result.verticalAlignment)
    }

    /** Verifies that box presenters merge alignment and minimum constraint propagation. */
    @Test
    fun boxPresenter_Merge() {
        // Arrange
        val first = BoxPresenter(contentAlignment = Alignment.Center, propagateMinConstraints = TriState.TRUE)
        val second = BoxPresenter(contentAlignment = Alignment.TopStart)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Alignment.TopStart, result.contentAlignment)
        assertEquals(TriState.TRUE, result.propagateMinConstraints)
    }

    /** Verifies that checkbox presenters merge explicit colors. */
    @Test
    fun checkboxPresenter_Merge() {
        // Arrange
        val colors = RedCheckboxColors
        val first = CheckboxPresenter()
        val second = CheckboxPresenter(colors = colors)

        // Act
        val result = first.merge(second)

        // Assert
        assertSame(colors, result.colors)
    }

    /** Verifies that switch presenters merge explicit colors. */
    @Test
    fun switchPresenter_Merge() {
        // Arrange
        val colors = RedSwitchColors
        val first = SwitchPresenter()
        val second = SwitchPresenter(colors = colors)

        // Act
        val result = first.merge(second)

        // Assert
        assertSame(colors, result.colors)
    }

    /** Verifies that text button presenters merge their nested button and text presenters. */
    @Test
    fun textButtonPresenter_Merge() {
        // Arrange
        val first = TextButtonPresenter(
            button = ButtonPresenter(type = ButtonType.OUTLINED),
            text = TextPresenter(maxLines = 2)
        )
        val second = TextButtonPresenter(text = TextPresenter(maxLines = 3))

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(ButtonType.OUTLINED, result.button.type)
        assertEquals(3, result.text.maxLines)
    }

    private object RedCheckboxColors : CheckboxColors {
        @Composable
        override fun borderColor(enabled: Boolean, state: ToggleableState): State<Color> = mutableStateOf(Color.Red)

        @Composable
        override fun boxColor(enabled: Boolean, state: ToggleableState): State<Color> = mutableStateOf(Color.Red)

        @Composable
        override fun checkmarkColor(state: ToggleableState): State<Color> = mutableStateOf(Color.Red)
    }

    private object RedSwitchColors : SwitchColors {
        @Composable
        override fun thumbColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(Color.Red)

        @Composable
        override fun trackColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(Color.Red)
    }
}
