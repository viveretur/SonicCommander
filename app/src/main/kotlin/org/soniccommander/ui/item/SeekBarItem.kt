package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class SeekBarItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = true) {

    private var progress = 0f

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    fun setProgress(value: Float) {
        val newProgress = value.coerceIn(0f, 1f)

        if (progress == newProgress)
            return

        progress = newProgress
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        setMeasuredDimension(
            MeasureSpec.getSize(widthMeasureSpec),
            resolveSize(metrics.lineHeight, heightMeasureSpec)
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val radius = metrics.cornerRadius
        val barHeight = metrics.seekBarHeight.toFloat()

        val top = (height - barHeight) / 2f
        val bottom = top + barHeight

        paint.color = theme.colours.progressBackground

        canvas.drawRoundRect(
            0f,
            top,
            width.toFloat(),
            bottom,
            radius,
            radius,
            paint
        )

        if (progress > 0f) {
            paint.color =
                if (itemFocused)
                    theme.colours.progressFocused
                else
                    theme.colours.progressForeground

            canvas.drawRoundRect(
                0f,
                top,
                width * progress,
                bottom,
                radius,
                radius,
                paint
            )
        }
    }
}
