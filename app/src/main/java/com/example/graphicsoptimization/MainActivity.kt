package com.example.graphicsoptimization

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLayoutDemo).setOnClickListener {
            startActivity(Intent(this, LayoutComparisonActivity::class.java))
        }

        findViewById<Button>(R.id.btnOverdrawDemo).setOnClickListener {
            startActivity(Intent(this, OverdrawDemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnOpenGLDemo).setOnClickListener {
            startActivity(Intent(this, OpenGLActivity::class.java))
        }
    }
}