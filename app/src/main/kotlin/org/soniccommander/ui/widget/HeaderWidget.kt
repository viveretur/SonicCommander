package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.service.connection.ConnectionState // temp
import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.item.ConnectionStatusItem
import org.soniccommander.ui.item.IconItem
import org.soniccommander.ui.item.ServerSelectorItem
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

    init {
        addView(settingsIcon)
        addView(serverSelector)
        addView(connectionStatus)

        serverSelector.setServerName("My Navidrome")
        connectionStatus.setConnectionState(ConnectionState.ERROR)
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)

        setMeasuredDimension(width, height)

        val itemHeightSpec =
            MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY)

        settingsIcon.measure(
            MeasureSpec.makeMeasureSpec(width, MeasureSpec.AT_MOST),
            itemHeightSpec
        )

        connectionStatus.measure(
            MeasureSpec.makeMeasureSpec(
                width - settingsIcon.measuredWidth,
                MeasureSpec.AT_MOST
            ),
            itemHeightSpec
        )

        val remainingWidth =
            width - settingsIcon.measuredWidth -
                connectionStatus.measuredWidth

        serverSelector.measure(
            MeasureSpec.makeMeasureSpec(
                remainingWidth.coerceAtLeast(0),
                MeasureSpec.AT_MOST
            ),
            itemHeightSpec
        )
    }

    override fun onLayout(
        changed: Boolean,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ) {
        settingsIcon.layout(
            0,
            0,
            settingsIcon.measuredWidth,
            height
        )

        serverSelector.layout(
            settingsIcon.measuredWidth,
            0,
            settingsIcon.measuredWidth +
                serverSelector.measuredWidth,
            height
        )

        connectionStatus.layout(
            width - connectionStatus.measuredWidth,
            0,
            width,
            height
        )
    }
}
