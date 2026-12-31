package com.bselzer.ktx.compose.ui.layout.appbar.top

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.appbar.action.ActionPolicy
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class TopAppBarPresenterTests {
    /** Verifies that top app bar presenters merge explicit values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = TopAppBarPresenter(
            title = TextPresenter(maxLines = 1),
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
            backgroundColor = Color.Red,
            elevation = 2.dp
        )
        val second = TopAppBarPresenter(
            title = TextPresenter(maxLines = 3),
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Blue)),
            actionPolicy = CustomActionPolicy,
            contentColor = Color.Yellow,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.title.maxLines)
        assertEquals(Color.Blue, result.icon.icon.tint)
        assertSame(CustomActionPolicy, result.actionPolicy)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(6.dp, result.elevation)
    }

    private object CustomActionPolicy : ActionPolicy {
        override val maxActions: Int
            @Composable get() = 7
    }
}
