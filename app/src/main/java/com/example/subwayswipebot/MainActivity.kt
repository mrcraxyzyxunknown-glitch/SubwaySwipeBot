package com.example.subwayswipebot

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(Color.WHITE)
        }
        val info = TextView(this).apply {
            text = "SUBWAY SWIPE BOT\n\n1. Enable the accessibility service.\n2. Open your game in Chrome.\n3. Return here and tap START.\n\nThis starter uses a timed swipe pattern. It does not see obstacles, so it may not avoid them reliably."
            textSize = 17f
            setTextColor(Color.BLACK)
        }
        val settings = Button(this).apply {
            text = "ENABLE ACCESSIBILITY"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val start = Button(this).apply {
            text = "START"
            setOnClickListener {
                SwipeAccessibilityService.instance?.startBot()
                    ?: run { info.text = "Enable 'Subway Swipe Bot' in Accessibility settings first, then return and tap START." }
            }
        }
        val stop = Button(this).apply {
            text = "STOP"
            setOnClickListener { SwipeAccessibilityService.instance?.stopBot() }
        }
        box.addView(info)
        box.addView(settings)
        box.addView(start)
        box.addView(stop)
        setContentView(box)
    }
}
