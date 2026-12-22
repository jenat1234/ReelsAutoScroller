package com.example.reelsautoscroller

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnEnable = findViewById<Button>(R.id.btnEnableAccessibility)
        val etInterval = findViewById<EditText>(R.id.etInterval)
        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnStop = findViewById<Button>(R.id.btnStop)

        btnEnable.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }

        btnStart.setOnClickListener {
            val service = AutoScrollService.instance
            if (service == null) {
                Toast.makeText(this, "Age Accessibility Permission ON koro!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val seconds = etInterval.text.toString().toLongOrNull() ?: 10L
            service.startAutoScroll(seconds * 1000L)
            Toast.makeText(this, "Auto-scroll shuru hoyeche ($seconds sec)", Toast.LENGTH_SHORT).show()
        }

        btnStop.setOnClickListener {
            AutoScrollService.instance?.stopAutoScroll()
            Toast.makeText(this, "Auto-scroll bondho hoyeche", Toast.LENGTH_SHORT).show()
        }
    }
}
