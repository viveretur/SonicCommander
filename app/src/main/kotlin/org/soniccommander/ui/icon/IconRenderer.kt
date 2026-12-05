package org.soniccommander.ui.icon

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path

object IconRenderer {

    private const val VIEW_SIZE = 24f
    private const val STROKE_WIDTH = 2f

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = STROKE_WIDTH
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    private val settingsTooth = Path().apply {
        moveTo(-4.5f, -6.5f)

        lineTo(-2.2f, -7.8f)
        lineTo(-2.2f, -8f)

        quadTo(-2.2f, -10f, -0.22f, -10f)
        lineTo(0.22f, -10f)
        quadTo(2.2f, -10f, 2.2f, -8f)

        lineTo(2.2f, -7.8f)
        lineTo(4.5f, -6.5f)
    }

    private val chevronDown = Path().apply {
        moveTo(6f, 9f)
        lineTo(12f, 15f)
        lineTo(18f, 9f)
    }

    fun draw(
        canvas: Canvas,
        icon: Icon,
        x: Float,
        y: Float,
        size: Float,
        colour: Int
    ) {
        paint.color = colour

        val saved = canvas.save()

        canvas.translate(x, y)
        canvas.scale(size / VIEW_SIZE, size / VIEW_SIZE)

        when (icon) {
            Icon.SETTINGS -> drawSettings(canvas)
            Icon.CHEVRON_DOWN -> canvas.drawPath(chevronDown, paint)
            else -> Unit
        }

        canvas.restoreToCount(saved)
    }

    private fun drawSettings(canvas: Canvas) {
        val saved = canvas.save()

        canvas.translate(12f, 12f)

        repeat(6) {
            canvas.drawPath(settingsTooth, paint)
            canvas.rotate(60f)
        }

        canvas.drawCircle(0f, 0f, 3f, paint)

        canvas.restoreToCount(saved)
    }
}
