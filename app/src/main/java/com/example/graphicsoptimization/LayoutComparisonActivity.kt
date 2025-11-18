package com.example.graphicsoptimization

import android.os.Bundle
import android.os.SystemClock
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class LayoutComparisonActivity : AppCompatActivity() {

    private lateinit var containerLayout: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_comparison)

        containerLayout = findViewById(R.id.containerLayout)

        // Nút Back
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnNested).setOnClickListener {
            testLayout(R.layout.layout_nested_linear)
        }

        findViewById<Button>(R.id.btnConstraint).setOnClickListener {
            testLayout(R.layout.layout_constraint)
        }
    }

    private fun testLayout(layoutId: Int) {
        containerLayout.removeAllViews()

        val startTime = SystemClock.elapsedRealtimeNanos()
        val view = layoutInflater.inflate(layoutId, containerLayout, false)
        val endTime = SystemClock.elapsedRealtimeNanos()

        containerLayout.addView(view)
    }
}