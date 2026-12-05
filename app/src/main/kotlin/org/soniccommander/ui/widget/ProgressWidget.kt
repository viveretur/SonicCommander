package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.item.SeekBarItem
import org.soniccommander.ui.item.PlaybackTimeItem
import org.soniccommander.ui.item.StreamFormatItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class ProgressWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Widget(context, theme, metrics, bordered = false) {

    private val seekBar =
        SeekBarItem(context, theme, metrics)

    private val playbackTime =
        PlaybackTimeItem(context, theme, metrics)

    private val streamFormat =
        StreamFormatItem(context, theme, metrics)

    private var positionMs = 102_000L
    private var durationMs = 239_000L

    init {
        addView(seekBar)
        addView(playbackTime)
        addView(streamFormat)

        // Temporary test data.
        updateProgress()
        streamFormat.setStreamFormat(
            "FLAC · 44.1 kHz · 16-bit · 984 kbps"
        )
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val barWidth =
            (width - 2 * metrics.padding).coerceAtLeast(0)

        val rowHeightSpec = MeasureSpec.makeMeasureSpec(
            metrics.lineHeight,
            MeasureSpec.EXACTLY
        )

        seekBar.measure(
            MeasureSpec.makeMeasureSpec(
                barWidth,
                MeasureSpec.EXACTLY
            ),
            rowHeightSpec
        )

        playbackTime.measure(
            MeasureSpec.makeMeasureSpec(
                width,
                MeasureSpec.AT_MOST
            ),
            rowHeightSpec
        )

        streamFormat.measure(
            MeasureSpec.makeMeasureSpec(
                (width - playbackTime.measuredWidth)
                    .coerceAtLeast(0),
                MeasureSpec.AT_MOST
            ),
            rowHeightSpec
        )
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        val barBottom = seekBar.measuredHeight

        seekBar.layout(
            metrics.padding,
            0,
            metrics.padding + seekBar.measuredWidth,
            barBottom
        )

        playbackTime.layout(
            0,
            barBottom,
            playbackTime.measuredWidth,
            barBottom + playbackTime.measuredHeight
        )

        streamFormat.layout(
            width - streamFormat.measuredWidth,
            barBottom,
            width,
            barBottom + streamFormat.measuredHeight
        )
    }

    private fun updateProgress() {
        seekBar.setProgress(
            if (durationMs > 0)
                positionMs.toFloat() / durationMs
            else
                0f
        )

        playbackTime.setPlaybackTime(
            positionMs / 1000,
            durationMs / 1000
        )
    }

    override fun handleInput(action: InputAction): Boolean {
        val offset = when (action) {
            InputAction.LEFT  -> -10_000L
            InputAction.RIGHT -> 10_000L
            else -> return super.handleInput(action)
        }

        positionMs = (positionMs + offset)
            .coerceIn(0L, durationMs)

        updateProgress()

        return true
    }
}
