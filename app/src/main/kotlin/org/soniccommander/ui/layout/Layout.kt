package org.soniccommander.ui.layout

import android.content.Context
import android.view.ViewGroup

import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.widget.HeaderWidget
import org.soniccommander.ui.widget.PlaybackControlsWidget

class Layout(
    context: Context,
    private val theme: Theme,
    private val metrics: UiMetrics
) : ViewGroup(context) {

    private val header = HeaderWidget(context, theme, metrics)
    private val playbackControls = PlaybackControlsWidget(context, theme, metrics)

    private val headerHeight = metrics.headerHeight + 2 * header.borderThickness
    private val playbackControlsHeight = metrics.controlHeight + 2 * playbackControls.borderThickness
    
    init {
        setBackgroundColor(theme.colours.background)

        addView(header)
        addView(playbackControls)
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

        playbackControls.measure(
            MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
            MeasureSpec.makeMeasureSpec(
                playbackControlsHeight,
                MeasureSpec.EXACTLY
            )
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
        playbackControls.layout(
            0,
            height - playbackControls.measuredHeight,
            width,
            height
        )
    }
}
