package org.soniccommander.ui.layout

import android.content.Context
import android.graphics.Rect
import android.view.ViewGroup

import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.item.Item
import org.soniccommander.ui.item.ContextMenuItem
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.widget.ContextMenuWidget
import org.soniccommander.ui.widget.HeaderWidget
import org.soniccommander.ui.widget.LibraryWidget
import org.soniccommander.ui.widget.ProgressWidget
import org.soniccommander.ui.widget.PlaybackControlsWidget
import org.soniccommander.ui.widget.QueueWidget
import org.soniccommander.ui.widget.ScrollableWidget
import org.soniccommander.ui.widget.Widget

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

    private var contextMenu: ContextMenuWidget? = null
    private var contextMenuAnchor: Item? = null

    private enum class FocusTarget {
        HEADER,
        LIBRARY,
        QUEUE,
        PROGRESS,
        PLAYBACK
    }

    private var focusTarget = FocusTarget.LIBRARY
    private var lastContentFocus = FocusTarget.LIBRARY

    init {
        setBackgroundColor(theme.colours.background)

        addView(header)
        addView(library)
        addView(queue)
        addView(progress)
        addView(playbackControls)

        widgetFor(focusTarget).setWidgetFocus(true)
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

        contextMenu?.measure(
            MeasureSpec.makeMeasureSpec(
                width, MeasureSpec.AT_MOST
            ),
            MeasureSpec.makeMeasureSpec(
                height, MeasureSpec.AT_MOST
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

        val menu = contextMenu
        val anchor = contextMenuAnchor

        if (menu != null && anchor != null) {
            val bounds = Rect(
                0, 0, anchor.width, anchor.height
            )

            offsetDescendantRectToMyCoords(anchor, bounds)

            val x = (bounds.right - menu.measuredWidth).coerceIn(
                0, (width - menu.measuredWidth).coerceAtLeast(0)
            )

            val y = bounds.top.coerceIn(
                0, (height - menu.measuredHeight).coerceAtLeast(0)
            )

            menu.layout(
                x,
                y,
                x + menu.measuredWidth,
                y + menu.measuredHeight
            )
        }
    }

    private fun widgetFor(target: FocusTarget): Widget =
        when (target) {
            FocusTarget.HEADER   -> header
            FocusTarget.LIBRARY  -> library
            FocusTarget.QUEUE    -> queue
            FocusTarget.PROGRESS -> progress
            FocusTarget.PLAYBACK -> playbackControls
        }

    private fun setFocus(target: FocusTarget) {
        if (focusTarget == target)
            return

        widgetFor(focusTarget).setWidgetFocus(false)
        focusTarget = target

        if (target == FocusTarget.LIBRARY ||
            target == FocusTarget.QUEUE)
            lastContentFocus = target

        widgetFor(focusTarget).setWidgetFocus(true)
    }

    fun handleInput(action: InputAction): Boolean {
        contextMenu?.let { menu ->
            when (action) {
                InputAction.BACK -> closeContextMenu()

                InputAction.OK -> {
                    val selectedAction = menu.selectedAction()
                    closeContextMenu()
                    selectedAction?.invoke()
                }

                else -> menu.handleInput(action)
            }

            return true
        }

        val widget = widgetFor(focusTarget)

        if (widget.bordered) {
            if (widget.entered) {
                if (action == InputAction.OK &&
                    widget is ScrollableWidget
                ) {
                    val items = widget.contextMenuItems()

                    if (items.isNotEmpty()) {
                        widget.focusedRow()?.let { anchor ->
                            openContextMenu(anchor, items)
                        }
                    }

                    return true
                }

                if (action == InputAction.BACK) {
                    widget.setEntered(false)
                    return true
                }

                widget.handleInput(action)
                return true
            }

            if (action == InputAction.OK) {
                widget.setEntered(true)
                return true
            }
        }

        if (widgetFor(focusTarget).handleInput(action))
            return true

        val target = when (action) {
            InputAction.UP -> when (focusTarget) {
                FocusTarget.HEADER   -> null
                FocusTarget.LIBRARY  -> FocusTarget.HEADER
                FocusTarget.QUEUE    -> FocusTarget.HEADER
                FocusTarget.PROGRESS -> lastContentFocus
                FocusTarget.PLAYBACK -> FocusTarget.PROGRESS
            }

            InputAction.DOWN -> when (focusTarget) {
                FocusTarget.HEADER   -> lastContentFocus
                FocusTarget.LIBRARY  -> FocusTarget.PROGRESS
                FocusTarget.QUEUE    -> FocusTarget.PROGRESS
                FocusTarget.PROGRESS -> FocusTarget.PLAYBACK
                FocusTarget.PLAYBACK -> null
            }

            InputAction.LEFT ->
                if (focusTarget == FocusTarget.QUEUE)
                    FocusTarget.LIBRARY
                else null

            InputAction.RIGHT ->
                if (focusTarget == FocusTarget.LIBRARY)
                    FocusTarget.QUEUE
                else null

            InputAction.OK,
            InputAction.BACK -> return false
        }

        target?.let { setFocus(it) }
        return true
    }

    private fun openContextMenu(
        anchor: Item,
        items: List<ContextMenuItem>
    ) {
        closeContextMenu()

        contextMenuAnchor = anchor

        val menu = ContextMenuWidget(
            context, theme, metrics, items
        )

        contextMenu = menu
        addView(menu)
    }

    private fun closeContextMenu() {
        contextMenu?.let { removeView(it) }

        contextMenu = null
        contextMenuAnchor = null
    }
}
