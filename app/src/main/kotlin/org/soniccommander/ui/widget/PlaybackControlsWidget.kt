package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.item.IconItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class PlaybackControlsWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Widget(context, theme, metrics, bordered = false) {

    private val previous =
        IconItem(context, theme, metrics, Icon.SKIP_BACK)

    private val playPause =
        IconItem(context, theme, metrics, Icon.PLAY)

    private val stop =
        IconItem(context, theme, metrics, Icon.STOP)

    private val next =
        IconItem(context, theme, metrics, Icon.SKIP_FORWARD)

    private val repeat =
        IconItem(context, theme, metrics, Icon.REPEAT)

    private val random =
        IconItem(context, theme, metrics, Icon.SHUFFLE)

    private val controls = listOf(
        previous,
        playPause,
        stop,
        next,
        repeat,
        random
    )

    private var playing = false
    private var repeatEnabled = false
    private var shuffleEnabled = false

    init {
        controls.forEach { addView(it) }
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val controlWidth =
            minOf(metrics.controlHeight, width / controls.size)

        val controlWidthSpec =
            MeasureSpec.makeMeasureSpec(
                controlWidth,
                MeasureSpec.EXACTLY
            )

        val controlHeightSpec =
            MeasureSpec.makeMeasureSpec(
                height,
                MeasureSpec.EXACTLY
            )

        controls.forEach {
            it.measure(controlWidthSpec, controlHeightSpec)
        }
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        val totalWidth = controls.sumOf { it.measuredWidth }

        var x = (width - totalWidth) / 2

        controls.forEach {
            it.layout(
                x,
                0,
                x + it.measuredWidth,
                height
            )

            x += it.measuredWidth
        }
    }

    override fun handleInput(action: InputAction): Boolean {
        if (action != InputAction.OK)
            return super.handleInput(action)

        when (focusedItem()) {
            playPause -> {
                playing = !playing

                playPause.setIcon(
                    if (playing) Icon.PAUSE
                    else Icon.PLAY
                )
            }

            stop -> {
                playing = false
                playPause.setIcon(Icon.PLAY)
            }

            repeat -> {
                repeatEnabled = !repeatEnabled
                repeat.setActive(repeatEnabled)
            }

            random -> {
                shuffleEnabled = !shuffleEnabled
                random.setActive(shuffleEnabled)
            }

            previous -> {}
            next -> {}
        }

        return true
    }
}
