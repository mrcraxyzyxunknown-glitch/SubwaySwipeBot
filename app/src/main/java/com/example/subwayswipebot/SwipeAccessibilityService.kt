package com.example.subwayswipebot

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class SwipeAccessibilityService : AccessibilityService() {
    companion object {
        var instance: SwipeAccessibilityService? = null
    }

    private val handler = Handler(Looper.getMainLooper())
    private var running = false
    private var step = 0

    // A basic repeating pattern: left, right, up, down.
    // These are test gestures, not obstacle-aware decisions.
    private val pattern = listOf("LEFT", "RIGHT", "UP", "DOWN")

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() { stopBot() }

    fun startBot() {
        if (running) return
        running = true
        step = 0
        handler.post(botLoop)
    }

    fun stopBot() {
        running = false
        handler.removeCallbacks(botLoop)
    }

    private val botLoop = object : Runnable {
        override fun run() {
            if (!running) return
            swipe(pattern[step % pattern.size])
            step++
            handler.postDelayed(this, 1100L)
        }
    }

    private fun swipe(direction: String) {
        val dm = resources.displayMetrics
        val x = dm.widthPixels / 2f
        val y = dm.heightPixels * 0.55f
        val dx = dm.widthPixels * 0.28f
        val dy = dm.heightPixels * 0.22f
        val path = Path()
        when (direction) {
            "LEFT" -> { path.moveTo(x + dx, y); path.lineTo(x - dx, y) }
            "RIGHT" -> { path.moveTo(x - dx, y); path.lineTo(x + dx, y) }
            "UP" -> { path.moveTo(x, y + dy); path.lineTo(x, y - dy) }
            else -> { path.moveTo(x, y - dy); path.lineTo(x, y + dy) }
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 180))
            .build()
        dispatchGesture(gesture, null, null)
    }

    override fun onDestroy() {
        stopBot()
        instance = null
        super.onDestroy()
    }
}
