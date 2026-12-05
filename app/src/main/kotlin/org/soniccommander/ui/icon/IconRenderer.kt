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

    private val sync = Path().apply {
        moveTo(20f, 7f)
        cubicTo(17.5f, 2.5f, 10f, 1.5f, 5f, 7f)
        lineTo(3f, 10f)

        moveTo(3f, 4f)
        lineTo(3f, 10f)
        lineTo(9f, 10f)

        moveTo(4f, 17f)
        cubicTo(6.5f, 21.5f, 14f, 22.5f, 19f, 17f)
        lineTo(21f, 14f)

        moveTo(15f, 14f)
        lineTo(21f, 14f)
        lineTo(21f, 20f)
    }

    private val chevronDown = Path().apply {
        moveTo(6f, 9f)
        lineTo(12f, 15f)
        lineTo(18f, 9f)
    }

    private val chevronRight = Path().apply {
        moveTo(9f, 6f)
        lineTo(15f, 12f)
        lineTo(9f, 18f)
    }
    
    private val play = Path().apply {
        moveTo(6f, 3f)
        lineTo(20f, 12f)
        lineTo(6f, 21f)
        close()
    }

    private val pause = Path().apply {
        addRoundRect(6f, 4f, 10f, 20f, 1f, 1f, Path.Direction.CW)
        addRoundRect(14f, 4f, 18f, 20f, 1f, 1f, Path.Direction.CW)
    }

    private val stop = Path().apply {
        addRoundRect(3f, 3f, 21f, 21f, 2f, 2f, Path.Direction.CW)
    }

    private val skipBack = Path().apply {
        moveTo(19f, 20f)
        lineTo(9f, 12f)
        lineTo(19f, 4f)
        close()

        moveTo(5f, 4f)
        lineTo(5f, 20f)
    }

    private val skipForward = Path().apply {
        moveTo(5f, 4f)
        lineTo(15f, 12f)
        lineTo(5f, 20f)
        close()

        moveTo(19f, 4f)
        lineTo(19f, 20f)
    }

    private val repeat = Path().apply {
        moveTo(17f, 2f)
        lineTo(21f, 6f)
        lineTo(17f, 10f)

        moveTo(3f, 11f)
        lineTo(3f, 10f)
        quadTo(3f, 6f, 7f, 6f)
        lineTo(21f, 6f)

        moveTo(7f, 22f)
        lineTo(3f, 18f)
        lineTo(7f, 14f)

        moveTo(21f, 13f)
        lineTo(21f, 14f)
        quadTo(21f, 18f, 17f, 18f)
        lineTo(3f, 18f)
    }

    private val shuffle = Path().apply {
        moveTo(3f, 3f)
        lineTo(21f, 21f)

        moveTo(15f, 21f)
        lineTo(21f, 21f)
        lineTo(21f, 15f)

        moveTo(3f, 21f)
        lineTo(9f, 15f)

        moveTo(15f, 9f)
        lineTo(21f, 3f)

        moveTo(15f, 3f)
        lineTo(21f, 3f)
        lineTo(21f, 9f)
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
            Icon.SYNC -> canvas.drawPath(sync, paint)

            Icon.CHEVRON_DOWN -> canvas.drawPath(chevronDown, paint)
            Icon.CHEVRON_RIGHT -> canvas.drawPath(chevronRight, paint)

            Icon.PLAY -> canvas.drawPath(play, paint)
            Icon.PAUSE -> canvas.drawPath(pause, paint)
            Icon.STOP -> canvas.drawPath(stop, paint)
            Icon.SKIP_BACK -> canvas.drawPath(skipBack, paint)
            Icon.SKIP_FORWARD -> canvas.drawPath(skipForward, paint)
            Icon.REPEAT -> canvas.drawPath(repeat, paint)
            Icon.SHUFFLE -> canvas.drawPath(shuffle, paint)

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
