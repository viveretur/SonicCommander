package org.soniccommander.ui.layout

import android.content.Context
import android.graphics.Paint
import android.graphics.Typeface
import android.util.TypedValue

import org.soniccommander.settings.Settings

import kotlin.math.ceil
import kotlin.math.roundToInt

class UiMetrics(context: Context, settings: Settings) {

    val typeface: Typeface =
        Typeface.create(settings.font, Typeface.NORMAL)

    val fontSize: Float = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_SP,
        settings.fontSize.toFloat(),
        context.resources.displayMetrics
    )

    private val fontMetrics = Paint().apply {
        typeface = this@UiMetrics.typeface
        textSize = fontSize
    }.fontMetrics

    val lineHeight: Int = ceil(fontMetrics.bottom - fontMetrics.top).toInt()

    val padding: Int = (fontSize / 4f).roundToInt().coerceAtLeast(1)

    val borderThickness: Int = (fontSize / 8f).roundToInt().coerceAtLeast(1)

    val cornerRadius: Float = fontSize / 8f

    val itemHeight: Int = lineHeight + 2 * padding

    val headerHeight: Int = itemHeight

    val iconSize: Int = fontSize.roundToInt()

    val controlHeight: Int = (itemHeight * 1.5f).roundToInt()

    val seekBarHeight: Int = (fontSize / 2f).roundToInt()
}
