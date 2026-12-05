package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class QueueItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : ScrollableLineItem(context, theme, metrics) {

    enum class State {
        EMPTY,
        HISTORY,
        PLAYING,
        UPCOMING,
        RANDOM
    }

    private var title = ""
    private var duration = ""
    private var state = State.EMPTY

    fun bind(
        title: String,
        duration: String,
        state: State
    ) {
        this.title = title
        this.duration = duration
        this.state = state

        invalidate()
    }

    override fun drawContent(canvas: Canvas) {
        if (state == State.EMPTY)
            return

        if (state == State.PLAYING && !itemFocused)
            canvas.drawColor(theme.colours.itemActive)

        textPaint.color = when (state) {
            State.HISTORY,
            State.RANDOM -> theme.colours.textSecondary

            else -> theme.colours.textPrimary
        }

        val baseline = textBaseline
        val padding = metrics.padding.toFloat()

        // Duration, right-aligned.
        textPaint.textAlign = Paint.Align.RIGHT

        canvas.drawText(
            duration,
            width - padding,
            baseline,
            textPaint
        )

        val titleRight =
            width - padding * 2 -
                textPaint.measureText(duration)

        // Song title, left-aligned.
        textPaint.textAlign = Paint.Align.LEFT

        if (titleRight > padding) {
            val saved = canvas.save()

            canvas.clipRect(
                padding,
                0f,
                titleRight,
                height.toFloat()
            )

            canvas.drawText(
                title,
                padding,
                baseline,
                textPaint
            )

            canvas.restoreToCount(saved)
        }
    }
}
