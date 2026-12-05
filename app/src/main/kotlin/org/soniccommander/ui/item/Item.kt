package org.soniccommander.ui.item

import android.content.Context
import android.view.View

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class Item(
    context: Context,
    protected val theme: Theme,
    protected val metrics: UiMetrics,
    val interactive: Boolean = true
) : View(context) {

    var itemFocused: Boolean = false
        private set

    fun setItemFocus(focused: Boolean) {
        if (focused && !interactive)
            return

        if (itemFocused == focused)
            return

        itemFocused = focused
        invalidate()
    }
}
