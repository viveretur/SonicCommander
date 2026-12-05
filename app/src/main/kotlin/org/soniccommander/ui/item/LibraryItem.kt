package org.soniccommander.ui.item

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint

import org.soniccommander.ui.icon.Icon
import org.soniccommander.ui.icon.IconRenderer
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.library.LibraryNode
import org.soniccommander.ui.theme.Theme

class LibraryItem(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : ScrollableLineItem(context, theme, metrics) {

    private var node: LibraryNode? = null
    private var depth = 0

    fun bind(node: LibraryNode?, depth: Int = 0) {
        this.node = node
        this.depth = depth

        invalidate()
    }

    override fun drawContent(canvas: Canvas) {
        val entry = node ?: return

        val iconSize = metrics.iconSize.toFloat()

        val x = metrics.padding + depth * iconSize
        val y = (height - iconSize) / 2f

        if (entry.isBranch) {
            IconRenderer.draw(
                canvas,
                if (entry.expanded)
                    Icon.CHEVRON_DOWN
                else
                    Icon.CHEVRON_RIGHT,
                x,
                y,
                iconSize,
                theme.colours.iconPrimary
            )
        }

        textPaint.color = theme.colours.textPrimary
        textPaint.textAlign = Paint.Align.LEFT

        canvas.drawText(
            entry.title,
            x + iconSize + metrics.padding,
            textBaseline,
            textPaint
        )
    }
}
