package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.icon.IconRenderer
import kotlin.math.ceil

class SyncItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : Item(context, theme, metrics) {

    private var status = ""

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = metrics.typeface
        textSize = metrics.fontSize
        color = theme.colours.textSecondary
    }

    private val focusPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = theme.colours.itemFocused
    }

    fun setStatus(text: String) {
        if (status == text)
            return

        status = text
        requestLayout()
        invalidate()
    }

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        var preferredWidth =
            metrics.iconSize + 2 * metrics.padding

        if (status.isNotEmpty()) {
            preferredWidth += metrics.padding +
                ceil(textPaint.measureText(status)).toInt()
        }

        setMeasuredDimension(
            resolveSize(preferredWidth, widthMeasureSpec),
            resolveSize(metrics.itemHeight, heightMeasureSpec)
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
                focusPaint
            )
        }

        val iconX = metrics.padding.toFloat()
        val iconY = (height - metrics.iconSize) / 2f

        IconRenderer.draw(
            canvas,
            Icon.SYNC,
            iconX,
            iconY,
            metrics.iconSize.toFloat(),
            theme.colours.iconPrimary
        )

        if (status.isNotEmpty()) {
            val textX = iconX + metrics.iconSize + metrics.padding

            val baseline = height / 2f -
                (textPaint.ascent() + textPaint.descent()) / 2f

            canvas.drawText(status, textX, baseline, textPaint)
        }
    }
}
