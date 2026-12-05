package org.soniccommander.ui.layout

import android.content.Context
import android.view.ViewGroup

import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.widget.HeaderWidget
import org.soniccommander.ui.widget.LibraryWidget
import org.soniccommander.ui.widget.ProgressWidget
import org.soniccommander.ui.widget.PlaybackControlsWidget
import org.soniccommander.ui.widget.QueueWidget

class Layout(
    context: Context,
    private val theme: Theme,
    private val metrics: UiMetrics
) : ViewGroup(context) {

    private val header = HeaderWidget(context, theme, metrics)
    private val library = LibraryWidget(context, theme, metrics)
    private val queue = QueueWidget(context, theme, metrics)
    private val progress = ProgressWidget(context, theme, metrics)
    private val playbackControls = PlaybackControlsWidget(context, theme, metrics)
    
    private val headerHeight = metrics.headerHeight + 2 * header.borderThickness
    private val progressHeight = 2 * metrics.lineHeight
    private val playbackControlsHeight = metrics.controlHeight + 2 * playbackControls.borderThickness

    init {
        setBackgroundColor(theme.colours.background)

        addView(header)
        addView(library)
        addView(queue)
        addView(progress)
        addView(playbackControls)
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val widgetWidthSpec = MeasureSpec.makeMeasureSpec(
            width,
            MeasureSpec.EXACTLY
        )

        header.measure(
            widgetWidthSpec,
            MeasureSpec.makeMeasureSpec(
                headerHeight,
                MeasureSpec.EXACTLY
            )
        )

        progress.measure(
            widgetWidthSpec,
            MeasureSpec.makeMeasureSpec(
                progressHeight,
                MeasureSpec.EXACTLY
            )
        )

        playbackControls.measure(
            widgetWidthSpec,
            MeasureSpec.makeMeasureSpec(
                playbackControlsHeight,
                MeasureSpec.EXACTLY
            )
        )

        val contentHeight = (
            height -
                header.measuredHeight -
                progress.measuredHeight -
                playbackControls.measuredHeight
        ).coerceAtLeast(0)

        val libraryWidth = width / 2
        val queueWidth = width - libraryWidth

        val contentHeightSpec = MeasureSpec.makeMeasureSpec(
            contentHeight,
            MeasureSpec.EXACTLY
        )

        library.measure(
            MeasureSpec.makeMeasureSpec(
                libraryWidth,
                MeasureSpec.EXACTLY
            ),
            contentHeightSpec
        )

        queue.measure(
            MeasureSpec.makeMeasureSpec(
                queueWidth,
                MeasureSpec.EXACTLY
            ),
            contentHeightSpec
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

        val progressBottom =
            height - playbackControls.measuredHeight

        progress.layout(
            0,
            progressBottom - progress.measuredHeight,
            width,
            progressBottom
        )

        playbackControls.layout(
            0,
            progressBottom,
            width,
            height
        )

        library.layout(
            0,
            header.measuredHeight,
            library.measuredWidth,
            header.measuredHeight + library.measuredHeight
        )

        queue.layout(
            width - queue.measuredWidth,
            header.measuredHeight,
            width,
            header.measuredHeight + queue.measuredHeight
        )
    }
}
