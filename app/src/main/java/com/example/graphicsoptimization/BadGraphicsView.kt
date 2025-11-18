package com.example.graphicsoptimization

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import kotlin.random.Random

class BadGraphicsView(context: Context) : GraphicsView(context) {

    private val shapes = mutableListOf<Shape>()

    init {
        // Tạo 100 hình (NHIỀU QUÁ)
        for (i in 0 until 100) {
            shapes.add(Shape(
                x = Random.nextFloat() * 1000,
                y = Random.nextFloat() * 1000,
                radius = Random.nextFloat() * 30 + 10,
                color = Color.rgb(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
            ))
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawColor(Color.BLACK)

        // Vẽ TỪNG HÌNH RIÊNG LẺ (KHÔNG TỐI ƯU)
        shapes.forEach { shape ->
            canvas.save()
            canvas.rotate(angle, shape.x, shape.y)

            paint.color = shape.color
            paint.style = android.graphics.Paint.Style.FILL

            // Vẽ hình chữ nhật
            canvas.drawRect(
                shape.x - shape.radius,
                shape.y - shape.radius,
                shape.x + shape.radius,
                shape.y + shape.radius,
                paint
            )

            // Vẽ viền (THÊM DRAW CALL)
            paint.color = Color.WHITE
            paint.style = android.graphics.Paint.Style.STROKE
            paint.strokeWidth = 2f
            canvas.drawRect(
                shape.x - shape.radius,
                shape.y - shape.radius,
                shape.x + shape.radius,
                shape.y + shape.radius,
                paint
            )

            canvas.restore()
        }

        // Hiển thị text
        paint.color = Color.RED
        paint.textSize = 40f
        paint.style = android.graphics.Paint.Style.FILL
        canvas.drawText("100 Shapes - NOT Optimized", 50f, 100f, paint)
        canvas.drawText("Many draw calls", 50f, 150f, paint)
    }

    data class Shape(val x: Float, val y: Float, val radius: Float, val color: Int)
}