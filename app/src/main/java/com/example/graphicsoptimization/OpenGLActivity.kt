package com.example.graphicsoptimization

import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class OpenGLActivity : AppCompatActivity() {

    private lateinit var container: FrameLayout
    private var currentView: GraphicsView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_opengl)

        container = findViewById(R.id.containerGraphics)

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnBadOpenGL).setOnClickListener {
            showBadGraphics()
        }

        findViewById<Button>(R.id.btnGoodOpenGL).setOnClickListener {
            showGoodGraphics()
        }

        // Mặc định hiện Bad
        showBadGraphics()
    }

    private fun showBadGraphics() {
        currentView?.stopAnimation()
        container.removeAllViews()

        currentView = BadGraphicsView(this)
        container.addView(currentView)
        currentView?.startAnimation()
    }

    private fun showGoodGraphics() {
        currentView?.stopAnimation()
        container.removeAllViews()

        currentView = GoodGraphicsView(this)
        container.addView(currentView)
        currentView?.startAnimation()
    }

    override fun onPause() {
        super.onPause()
        currentView?.stopAnimation()
    }

    override fun onDestroy() {
        super.onDestroy()
        currentView?.stopAnimation()
    }
}