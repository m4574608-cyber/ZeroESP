
package com.zero.esp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(13, 16, 23))
        }

        val title = TextView(this).apply {
            text = "ZERO ESP"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "STANDOFF 2 UI"
            textSize = 14f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(subtitle)

        listOf(
            "ESP BOX",
            "ESP LINE",
            "ESP DISTANCE",
            "ESP HEALTH"
        ).forEach { name ->
            val toggle = Switch(this).apply {
                text = name
                textSize = 16f
                setTextColor(Color.WHITE)
                setPadding(10, 20, 10, 20)
            }
            layout.addView(toggle)
        }

        setContentView(layout)
    }
}
