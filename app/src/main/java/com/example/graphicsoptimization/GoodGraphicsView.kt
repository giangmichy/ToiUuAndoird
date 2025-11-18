package com.example.graphicsoptimization

import android.content.Context
import android.graphics.*

class GoodGraphicsView(context: Context) : GraphicsView(context) {

    private val path = Path()
    private val colors = intArrayOf(
        Color.RED, Color.GREEN, Color.BLUE,
        Color.YELLOW, Color.CYAN, Color.MAGENTA
    )

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawColor(Color.BLACK)

        val centerX = width / 2f
        val centerY = height / 2f
        val size = 150f

        canvas.save()
        canvas.rotate(angle, centerX, centerY)

        // Vẽ 1 KHỐI LẬP PHƯƠNG 3D (GIẢ LẬP)
        // Sử dụng Path để VẼ 1 LẦN (TỐI ƯU)

        // Mặt trước (đỏ)
        paint.color = colors[0]
        paint.style = Paint.Style.FILL
        path.reset()
        path.moveTo(centerX - size, centerY - size)
        path.lineTo(centerX + size, centerY - size)
        path.lineTo(centerX + size, centerY + size)
        path.lineTo(centerX - size, centerY + size)
        path.close()
        canvas.drawPath(path, paint)

        // Mặt phải (xanh lá)
        paint.color = colors[1]
        path.reset()
        path.moveTo(centerX + size, centerY - size)
        path.lineTo(centerX + size + 80, centerY - size - 80)
        path.lineTo(centerX + size + 80, centerY + size - 80)
        path.lineTo(centerX + size, centerY + size)
        path.close()
        canvas.drawPath(path, paint)

        // Mặt trên (xanh dương)
        paint.color = colors[2]
        path.reset()
        path.moveTo(centerX - size, centerY - size)
        path.lineTo(centerX + size, centerY - size)
        path.lineTo(centerX + size + 80, centerY - size - 80)
        path.lineTo(centerX - size + 80, centerY - size - 80)
        path.close()
        canvas.drawPath(path, paint)

        canvas.restore()

        // Hiển thị text
        paint.color = Color.GREEN
        paint.textSize = 40f
        paint.style = Paint.Style.FILL
        canvas.drawText("1 Cube - Optimized", 50f, 100f, paint)
        canvas.drawText("Fewer draw calls", 50f, 150f, paint)

    }
}

