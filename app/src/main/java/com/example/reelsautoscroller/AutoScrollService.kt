package com.example.reelsautoscroller

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class AutoScrollService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private val scrollRunnable = object : Runnable {
        override fun run() {
            if (isScrolling) {
                performSwipeUp()
                handler.postDelayed(this, scrollIntervalMs)
            }
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}

    override fun onInterrupt() {
        stopAutoScroll()
    }

    override fun onDestroy() {
        stopAutoScroll()
        instance = null
        super.onDestroy()
    }

    fun startAutoScroll(intervalMs: Long = 10_000L) {
        scrollIntervalMs = intervalMs
        isScrolling = true
        handler.removeCallbacks(scrollRunnable)
        handler.postDelayed(scrollRunnable, scrollIntervalMs)
    }

    fun stopAutoScroll() {
        isScrolling = false
        handler.removeCallbacks(scrollRunnable)
    }

    private fun performSwipeUp() {
        val metrics = resources.displayMetrics
        val x = metrics.widthPixels * 0.5f
        val startY = metrics.heightPixels * 0.8f
        val endY = metrics.heightPixels * 0.2f

        val path = Path().apply {
            moveTo(x, startY)
            lineTo(x, endY)
        }

        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 300))
            .build()

        dispatchGesture(gesture, null, null)
    }

    companion object {
        @Volatile
        var instance: AutoScrollService? = null
            private set

        @Volatile
        var isScrolling: Boolean = false
            private set

        var scrollIntervalMs: Long = 10_000L
    }
}
