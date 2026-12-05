package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

import kotlin.math.ceil

class StreamFormatItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = false) {

    private var formatText = ""

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.textSecondary
        textAlign = Paint.Align.RIGHT
    }

    fun setStreamFormat(text: String) {
        if (formatText == text)
            return

        formatText = text

        requestLayout()
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val desiredWidth =
            ceil(paint.measureText(formatText)).toInt() +
                2 * metrics.padding

        setMeasuredDimension(
            resolveSize(desiredWidth, widthMeasureSpec),
            resolveSize(metrics.itemHeight, heightMeasureSpec)
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val baseline =
            height / 2f - (paint.ascent() + paint.descent()) / 2f

        canvas.drawText(
            formatText,
            (width - metrics.padding).toFloat(),
            baseline,
            paint
        )
    }
}
