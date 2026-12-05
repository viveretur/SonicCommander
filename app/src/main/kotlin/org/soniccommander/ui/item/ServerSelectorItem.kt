package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.icon.IconRenderer
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

import kotlin.math.ceil

class ServerSelectorItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics, interactive = true) {

    private var serverName = "No server selected"

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.textPrimary
    }

    fun setServerName(name: String) {
        if (serverName == name)
            return

        serverName = name

        requestLayout()
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val desiredWidth =
            ceil(paint.measureText(serverName)).toInt() +
                metrics.iconSize +
                3 * metrics.padding

        setMeasuredDimension(
            resolveSize(desiredWidth, widthMeasureSpec),
            resolveSize(metrics.itemHeight, heightMeasureSpec)
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (itemFocused)
            canvas.drawColor(theme.colours.itemFocused)

        val baseline = height / 2f - (paint.ascent() + paint.descent()) / 2f
        canvas.drawText(
            serverName,
            metrics.padding.toFloat(),
            baseline,
            paint
        )
        
        val size = metrics.iconSize.toFloat()
        IconRenderer.draw(
            canvas,
            Icon.CHEVRON_DOWN,
            canvasTextEnd(),
            (height - size) / 2f,
            size,
            theme.colours.iconPrimary
        )
    }

    private fun canvasTextEnd(): Float =
        paint.measureText(serverName) + 2 * metrics.padding
}
