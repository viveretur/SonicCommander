package org.soniccommander.ui.widget

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.ViewGroup

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class Widget(
    context: Context,
    protected val theme: Theme,
    protected val metrics: UiMetrics,
    val bordered: Boolean = true
) : ViewGroup(context) {

    private val decoration = GradientDrawable()

    val borderThickness: Int = if (bordered) metrics.borderThickness else 0

    var widgetFocused: Boolean = false
        private set

    init {
        decoration.setColor(theme.colours.widgetBackground)
        background = decoration

        updateBorder()
    }

    fun setWidgetFocus(focused: Boolean) {
        if (widgetFocused == focused)
            return

        widgetFocused = focused
        updateBorder()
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
}
