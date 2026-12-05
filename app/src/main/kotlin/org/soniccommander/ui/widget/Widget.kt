package org.soniccommander.ui.widget

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.ViewGroup

import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.item.Item
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class Widget(
    context: Context,
    protected val theme: Theme,
    protected val metrics: UiMetrics,
    val bordered: Boolean = true
) : ViewGroup(context) {

    private val decoration = GradientDrawable()
    private var focusedItemIndex = 0
    var entered = false
        private set
    
    val borderThickness: Int = if (bordered) metrics.borderThickness else 0

    var widgetFocused: Boolean = false
        private set

    init {
        decoration.setColor(theme.colours.widgetBackground)
        background = decoration

        updateBorder()
    }

    fun setEntered(value: Boolean) {
        if (entered == value)
            return

        entered = value
        updateItemFocus()
    }

    fun setWidgetFocus(focused: Boolean) {
        if (widgetFocused == focused)
            return

        widgetFocused = focused
        updateBorder()

        updateItemFocus()
    }

    private fun updateBorder() {
        decoration.setStroke(
            borderThickness,
            if (widgetFocused)
                theme.colours.widgetFocusedBorder
            else
                theme.colours.widgetBorder
        )
    }

    private fun interactiveItems(): List<Item> =
        (0 until childCount)
            .mapNotNull { getChildAt(it) as? Item }
            .filter { it.interactive }

    protected open fun updateItemFocus() {
        interactiveItems().forEachIndexed { index, item ->
            item.setItemFocus(
                widgetFocused &&
                (!bordered || entered) &&
                index == focusedItemIndex
            )
        }
    }

    protected fun focusedItem(): Item? =
        interactiveItems().getOrNull(focusedItemIndex)

    open fun handleInput(action: InputAction): Boolean {
        if (bordered)
            return false

        val items = interactiveItems()

        if (items.isEmpty())
            return false

        val nextIndex = when (action) {
            InputAction.LEFT  -> focusedItemIndex - 1
            InputAction.RIGHT -> focusedItemIndex + 1
            else -> return false
        }

        focusedItemIndex = nextIndex.coerceIn(0, items.lastIndex)
        updateItemFocus()

        return true
    }
}
