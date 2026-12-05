package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

import kotlin.math.ceil

class PlaybackTimeItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = false) {

    private var timeText = "0:00 / 0:00"

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.textPrimary
    }

    fun setPlaybackTime(elapsed: Long, duration: Long) {
        val text = "${formatTime(elapsed)} / ${formatTime(duration)}"

        if (timeText == text)
            return

        timeText = text

        requestLayout()
        invalidate()
    }

    private fun formatTime(seconds: Long): String {
        val hours = seconds / 3600
        val minutes = (seconds / 60) % 60
        val remainder = (seconds % 60).toString().padStart(2, '0')

        return if (hours > 0)
            "$hours:${minutes.toString().padStart(2, '0')}:$remainder"
        else
            "$minutes:$remainder"
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val desiredWidth =
            ceil(paint.measureText(timeText)).toInt() +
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
            timeText,
            metrics.padding.toFloat(),
            baseline,
            paint
        )
    }
}
