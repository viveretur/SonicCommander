package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.icon.IconRenderer
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class IconItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics,
    icon: Icon
) : Item(context, theme, metrics, interactive = true) {

    private val backgroundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = theme.colours.itemFocused
    }

    private var currentIcon: Icon = icon

    fun setIcon(icon: Icon) {
        if (currentIcon == icon)
            return

        currentIcon = icon
        invalidate()
    }

    private var active = false

    fun setActive(value: Boolean) {
        if (active == value)
            return

        active = value
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        val desiredSize = metrics.iconSize + 2 * metrics.padding

        setMeasuredDimension(
            resolveSize(desiredSize, widthMeasureSpec),
            resolveSize(desiredSize, heightMeasureSpec)
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (itemFocused) {
            canvas.drawRoundRect(
                0f,
                0f,
                width.toFloat(),
                height.toFloat(),
                metrics.cornerRadius,
                metrics.cornerRadius,
                backgroundPaint
            )
        }

        val size = metrics.iconSize.toFloat()
        val x = (width - size) / 2f
        val y = (height - size) / 2f

        IconRenderer.draw(
            canvas,
            currentIcon,
            x,
            y,
            size,
            if (active)
                theme.colours.iconActive
            else
                theme.colours.iconPrimary
        )
    }
}
