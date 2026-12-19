package com.zero.esp

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.View

class EspPreviewView(context: Context) : View(context) {
    var showBoxes = true
    var showLines = true
    var showDistance = true
    var showHealth = false

    private val boxPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(70, 220, 150)
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(255, 190, 70)
        strokeWidth = 2.5f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 28f
    }

    private val panelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(25, 31, 43)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawRoundRect(
            RectF(0f, 0f, width.toFloat(), height.toFloat()),
            18f, 18f, panelPaint
        )

        canvas.drawText("ESP PREVIEW — DEMO", 22f, 38f, textPaint)

        val targets = listOf(
            Target(width * .32f, height * .48f, "12 m"),
            Target(width * .68f, height * .58f, "24 m")
        )

        for (target in targets) {
            val rect = RectF(
                target.x - 42f, target.y - 78f,
                target.x + 42f, target.y + 78f
            )

            if (showLines) {
                canvas.drawLine(
                    width / 2f, height.toFloat() - 12f,
                    target.x, rect.bottom, linePaint
                )
            }

            if (showBoxes) canvas.drawRoundRect(rect, 5f, 5f, boxPaint)
            if (showDistance) {
                canvas.drawText(target.distance, rect.left, rect.top - 12f, textPaint)
            }
        }
    }

    private data class Target(
        val x: Float,
        val y: Float,
        val distance: String
    )
}
