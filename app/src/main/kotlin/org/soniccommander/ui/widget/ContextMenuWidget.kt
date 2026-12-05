package org.soniccommander.ui.widget

import android.content.Context
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.item.ContextMenuItem
import org.soniccommander.ui.input.InputAction

class ContextMenuWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics,
    private val items: List<ContextMenuItem>
) : Widget(context, theme, metrics, bordered = true) {

    private var cursorIndex = 0

    init {
        items.forEach { addView(it) }

        setWidgetFocus(true)
        setEntered(true)
    }

    override fun updateItemFocus() {
        items.forEachIndexed { index, item ->
            item.setItemFocus(
                widgetFocused && index == cursorIndex
            )
        }
    }

    fun selectedAction(): (() -> Unit)? =
        items.getOrNull(cursorIndex)?.action

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val preferredWidth =
            (items.maxOfOrNull { it.preferredWidth } ?: 0) +
            2 * borderThickness

        val preferredHeight =
            items.size * metrics.itemHeight +
            2 * borderThickness

        val width = resolveSize(
            preferredWidth, widthMeasureSpec
        )

        val height = resolveSize(
            preferredHeight, heightMeasureSpec
        )

        setMeasuredDimension(width, height)

        val itemWidthSpec = MeasureSpec.makeMeasureSpec(
            (width - 2 * borderThickness).coerceAtLeast(0),
            MeasureSpec.EXACTLY
        )

        val itemHeightSpec = MeasureSpec.makeMeasureSpec(
            metrics.itemHeight,
            MeasureSpec.EXACTLY
        )

        items.forEach {
            it.measure(itemWidthSpec, itemHeightSpec)
        }
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        var y = borderThickness

        items.forEach {
            it.layout(
                borderThickness,
                y,
                width - borderThickness,
                y + it.measuredHeight
            )

            y += it.measuredHeight
        }
    }

    override fun handleInput(action: InputAction): Boolean {
        if (items.isEmpty())
            return false

        val offset = when (action) {
            InputAction.UP   -> -1
            InputAction.DOWN -> 1
            else -> return false
        }

        cursorIndex = (cursorIndex + offset)
            .coerceIn(0, items.lastIndex)

        updateItemFocus()

        return true
    }
}
