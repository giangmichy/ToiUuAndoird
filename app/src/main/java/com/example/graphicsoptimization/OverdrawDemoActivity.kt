package com.example.graphicsoptimization

import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class OverdrawDemoActivity : AppCompatActivity() {

    private lateinit var containerOverdraw: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_overdraw)

        containerOverdraw = findViewById(R.id.containerOverdraw)

        // Nút Back
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnBadOverdraw).setOnClickListener {
            showLayout(R.layout.layout_overdraw_bad)
        }

        findViewById<Button>(R.id.btnGoodOverdraw).setOnClickListener {
            showLayout(R.layout.layout_overdraw_good)
        }

        // Hiển thị bad layout mặc định
        showLayout(R.layout.layout_overdraw_bad)
    }

    private fun showLayout(layoutId: Int) {
        containerOverdraw.removeAllViews()
        val view = layoutInflater.inflate(layoutId, containerOverdraw, false)
        containerOverdraw.addView(view)
    }
}