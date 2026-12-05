package org.soniccommander.ui.item

import kotlin.math.ceil

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.service.connection.ConnectionState
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class ConnectionStatusItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = false) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.connectionDisconnected
    }

    private var state = ConnectionState.DISCONNECTED

    private val statusText: String
        get() = when (state) {
            ConnectionState.DISCONNECTED -> "Disconnected"
            ConnectionState.CONNECTING -> "Connecting"
            ConnectionState.CONNECTED -> "Connected"
            ConnectionState.ERROR -> "Connection error"
        }

    fun setConnectionState(newState: ConnectionState) {
        if (state == newState)
            return

        state = newState

        paint.color = when (state) {
            ConnectionState.DISCONNECTED ->
                theme.colours.connectionDisconnected
            ConnectionState.CONNECTING ->
                theme.colours.connectionConnecting
            ConnectionState.CONNECTED ->
                theme.colours.connectionConnected
            ConnectionState.ERROR ->
                theme.colours.connectionError
        }

        requestLayout()
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val desiredWidth =
            ceil(paint.measureText(statusText)).toInt() +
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
            statusText,
            metrics.padding.toFloat(),
            baseline,
            paint
        )
    }
}
