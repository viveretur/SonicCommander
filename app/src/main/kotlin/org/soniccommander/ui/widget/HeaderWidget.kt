package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.service.connection.ConnectionState // temp
import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.item.ConnectionStatusItem
import org.soniccommander.ui.item.IconItem
import org.soniccommander.ui.item.ServerSelectorItem
import org.soniccommander.ui.item.SyncItem
import org.soniccommander.ui.item.Item
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class HeaderWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Widget(context, theme, metrics, bordered = false) {

    private val connectionStatus = ConnectionStatusItem(context, theme, metrics)
    private val settingsIcon = IconItem(context, theme, metrics, Icon.SETTINGS)
    private val serverSelector = ServerSelectorItem(context, theme, metrics)
    private val syncItem = SyncItem(context, theme, metrics)

    init {
        addView(settingsIcon)
        addView(serverSelector)
        addView(syncItem)
        addView(connectionStatus)

        serverSelector.setServerName("My Navidrome")
        connectionStatus.setConnectionState(ConnectionState.ERROR)
        syncItem.setStatus("Syncing: 42%")
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val heightSpec = MeasureSpec.makeMeasureSpec(
            height, MeasureSpec.EXACTLY
        )

        var remainingWidth = width

        fun measureItem(item: Item) {
            item.measure(
                MeasureSpec.makeMeasureSpec(
                    remainingWidth, MeasureSpec.AT_MOST
                ),
                heightSpec
            )

            remainingWidth = (remainingWidth -
                item.measuredWidth).coerceAtLeast(0)
        }

        measureItem(settingsIcon)
        measureItem(connectionStatus)
        measureItem(serverSelector)
        measureItem(syncItem)
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        var x = 0

        fun layoutItem(item: Item) {
            item.layout(
                x,
                0,
                x + item.measuredWidth,
                height
            )

            x += item.measuredWidth
        }

        layoutItem(settingsIcon)
        layoutItem(serverSelector)
        layoutItem(syncItem)

        connectionStatus.layout(
            width - connectionStatus.measuredWidth,
            0,
            width,
            height
        )
    }
}
