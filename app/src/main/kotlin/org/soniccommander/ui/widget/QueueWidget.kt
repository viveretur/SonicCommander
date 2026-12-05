package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.item.ContextMenuItem
import org.soniccommander.ui.item.QueueItem
import org.soniccommander.ui.item.ScrollableLineItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class QueueWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : ScrollableWidget(context, theme, metrics) {

    override val itemCount: Int
        get() = entries.size
    
    // Temporary data model for UI testing.
    private data class Entry(
        val title: String,
        val duration: String,
        val state: QueueItem.State
    )

    private val entries = listOf(
        Entry(
            "White Heart — Desert Rose",
            "4:43",
            QueueItem.State.HISTORY
        ),
        Entry(
            "The Prodigy — Firestarter",
            "4:40",
            QueueItem.State.HISTORY
        ),
        Entry(
            "Stryper — Calling on You",
            "3:59",
            QueueItem.State.PLAYING
        ),
        Entry(
            "White Heart — Freedom Road",
            "4:45",
            QueueItem.State.UPCOMING
        ),
        Entry(
            "Stryper — Honestly",
            "4:08",
            QueueItem.State.UPCOMING
        ),
        Entry(
            "The Prodigy — Breathe",
            "5:35",
            QueueItem.State.UPCOMING
        ),
        Entry(
            "Random Song",
            "",
            QueueItem.State.RANDOM
        )
    )

    override fun createRow(): ScrollableLineItem =
        QueueItem(context, theme, metrics)

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)

        refreshRows()
    }

    override fun refreshRows() {
        rows.forEachIndexed { index, row ->
            val item = row as QueueItem
            val entry = entries.getOrNull(firstVisibleIndex + index)

            if (entry != null) {
                item.bind(
                    entry.title,
                    entry.duration,
                    entry.state
                )
            } else {
                item.bind("", "", QueueItem.State.EMPTY)
            }
        }
        updateItemFocus()
    }

    override fun contextMenuItems(): List<ContextMenuItem> {
        val entry = entries.getOrNull(cursorIndex)
            ?: return emptyList()

        return when (entry.state) {
            QueueItem.State.HISTORY -> listOf(
                ContextMenuItem(
                    context, theme, metrics, "Queue"
                ) {},
                ContextMenuItem(
                    context, theme, metrics, "Play From Here"
                ) {}
            )

            QueueItem.State.UPCOMING -> listOf(
                ContextMenuItem(
                    context, theme, metrics, "Move up"
                ) {},
                ContextMenuItem(
                    context, theme, metrics, "Move down"
                ) {},
                ContextMenuItem(
                    context, theme, metrics, "Remove"
                ) {},
                ContextMenuItem(
                    context, theme, metrics, "Play From Here"
                ) {}
            )

            else -> emptyList()
        }
    }
}
