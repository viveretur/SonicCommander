package org.soniccommander.ui.layout

import android.content.Context
import android.view.ViewGroup

import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.widget.HeaderWidget

class Layout(
    context: Context,
    private val theme: Theme,
    private val metrics: UiMetrics
) : ViewGroup(context) {

    private val header = HeaderWidget(context, theme, metrics)

    private val headerHeight =
        metrics.headerHeight + 2 * header.borderThickness

    init {
        setBackgroundColor(theme.colours.background)

        addView(header)
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        header.measure(
            MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
            MeasureSpec.makeMeasureSpec(headerHeight, MeasureSpec.EXACTLY)
        )
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        header.layout(
            0,
            0,
            header.measuredWidth,
            header.measuredHeight
        )
    }
}
