package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.item.ScrollableLineItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class ScrollableWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Widget(context, theme, metrics, bordered = true) {

    protected val rows = mutableListOf<ScrollableLineItem>()

    protected abstract fun createRow(): ScrollableLineItem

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
}
