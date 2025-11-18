package com.example.graphicsoptimization

import android.content.Context
import android.graphics.*
import android.os.Handler
import android.os.Looper
import android.view.View

abstract class GraphicsView(context: Context) : View(context) {

    protected val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    protected var angle = 0f
    private val handler = Handler(Looper.getMainLooper())
    private var isAnimating = false

    private val animationRunnable = object : Runnable {
        override fun run() {
            if (isAnimating) {
                angle += 2f
                if (angle >= 360f) angle = 0f
                invalidate()
                handler.postDelayed(this, 16) // ~60 FPS
            }
        }
    }

    fun startAnimation() {
        isAnimating = true
        handler.post(animationRunnable)
    }

    fun stopAnimation() {
        isAnimating = false
        handler.removeCallbacks(animationRunnable)
    }
}