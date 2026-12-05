package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.item.ContextMenuItem
import org.soniccommander.ui.item.ScrollableLineItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class ScrollableWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Widget(context, theme, metrics, bordered = true) {

    protected val rows = mutableListOf<ScrollableLineItem>()

    protected var firstVisibleIndex = 0
        private set

    protected var cursorIndex = 0
        private set

    protected abstract val itemCount: Int

    protected abstract fun refreshRows()

    protected abstract fun createRow(): ScrollableLineItem

    open fun contextMenuItems(): List<ContextMenuItem> =
        emptyList()

    private fun resizeRowPool(count: Int) {
        while (rows.size > count) {
            val row = rows.removeAt(rows.lastIndex)
            removeViewInLayout(row)
        }

        while (rows.size < count) {
            val row = createRow()
            rows.add(row)
            addViewInLayout(
                row,
                -1,
                LayoutParams(
                    LayoutParams.MATCH_PARENT,
                    metrics.itemHeight
                ),
                true
            )
        }
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val contentWidth =
            (width - 2 * borderThickness).coerceAtLeast(0)

        val contentHeight =
            (height - 2 * borderThickness).coerceAtLeast(0)

        resizeRowPool(contentHeight / metrics.itemHeight)

        val rowWidthSpec = MeasureSpec.makeMeasureSpec(
            contentWidth,
            MeasureSpec.EXACTLY
        )

        val rowHeightSpec = MeasureSpec.makeMeasureSpec(
            metrics.itemHeight,
            MeasureSpec.EXACTLY
        )

        rows.forEach {
            it.measure(rowWidthSpec, rowHeightSpec)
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

        rows.forEach {
            it.layout(
                borderThickness,
                y,
                width - borderThickness,
                y + it.measuredHeight
            )

            y += it.measuredHeight
        }
    }

    override fun updateItemFocus() {
        rows.forEachIndexed { index, row ->
            val dataIndex = firstVisibleIndex + index

            row.setItemFocus(
                widgetFocused &&
                entered &&
                dataIndex < itemCount &&
                dataIndex == cursorIndex
            )
        }
    }

    override fun handleInput(action: InputAction): Boolean {
        if (!entered)
            return false

        val offset = when (action) {
            InputAction.UP   -> -1
            InputAction.DOWN -> 1
            else -> return false
        }

        moveCursor(cursorIndex + offset)

        return true
    }

    protected fun moveCursor(index: Int) {
        if (itemCount == 0 || rows.isEmpty())
            return

        cursorIndex = index.coerceIn(0, itemCount - 1)

        val previousFirst = firstVisibleIndex

        if (cursorIndex < firstVisibleIndex)
            firstVisibleIndex = cursorIndex
        else if (cursorIndex >= firstVisibleIndex + rows.size)
            firstVisibleIndex = cursorIndex - rows.size + 1

        if (firstVisibleIndex != previousFirst)
            refreshRows()

        updateItemFocus()
    }

    protected fun refreshContent() {
        cursorIndex = cursorIndex.coerceIn(
            0, (itemCount - 1).coerceAtLeast(0)
        )

        firstVisibleIndex = firstVisibleIndex.coerceIn(
            0, (itemCount - rows.size).coerceAtLeast(0)
        )

        refreshRows()
        updateItemFocus()
    }

    fun focusedRow(): ScrollableLineItem? =
        rows.getOrNull(cursorIndex - firstVisibleIndex)
}
