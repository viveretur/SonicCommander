package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme

class ContextMenuItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics,
    val title: String,
    val action: () -> Unit
) : ScrollableLineItem(context, theme, metrics) {

    val preferredWidth: Int
        get() = kotlin.math.ceil(
            textPaint.measureText(title)
        ).toInt() + 2 * metrics.padding

    override fun drawContent(canvas: Canvas) {
        canvas.drawText(
            title,
            metrics.padding.toFloat(),
            textBaseline,
            textPaint
        )
    }
}
