package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

abstract class ScrollableLineItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = true) {

    protected val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.textPrimary
    }

    protected val textBaseline: Float
        get() = height / 2f -
            (textPaint.ascent() + textPaint.descent()) / 2f

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        setMeasuredDimension(
            MeasureSpec.getSize(widthMeasureSpec),
            resolveSize(metrics.itemHeight, heightMeasureSpec)
        )
    }

    final override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawColor(
            if (itemFocused)
                theme.colours.itemFocused
            else
                theme.colours.itemBackground
        )

        drawContent(canvas)
    }

    protected abstract fun drawContent(canvas: Canvas)
}
