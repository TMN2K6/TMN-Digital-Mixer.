
package com.tmn.digitalmixer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 24, 18, 18)
            setBackgroundColor(Color.rgb(13, 18, 27))
        }

        fun text(value: String, size: Float): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                setPadding(8, 12, 8, 12)
            }
        }

        val title = text("TMN DIGITAL MIXER", 23f)
        title.setTypeface(null, Typeface.BOLD)
        root.addView(title)

        root.addView(text("PROFESSIONAL AUDIO CONTROL", 11f))

        val status = text("● Chưa kết nối", 14f)
        status.setTextColor(Color.rgb(255, 190, 70))
        root.addView(status)

        val ip = EditText(this).apply {
            hint = "Địa chỉ thiết bị Wi-Fi"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
        }
        root.addView(ip)

        val connect = Button(this).apply {
            text = "KẾT NỐI"
        }
        root.addView(connect)

        connect.setOnClickListener {
            status.text = "● Chưa kiểm tra kết nối"
        }

        val scroll = ScrollView(this)
        val controls = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val sections = listOf(
            "MICROPHONE",
            "MUSIC",
            "ECHO",
            "REVERB",
            "MAIN OUTPUT"
        )

        for (section in sections) {
            controls.addView(text(section, 18f))

            val seek = SeekBar(this).apply {
                max = 100
                progress = 50
            }
            controls.addView(seek)
        }

        controls.addView(text("EQUALIZER", 20f))

        for (i in 1..10) {
            controls.addView(text("EQ Band $i", 13f))
            controls.addView(SeekBar(this).apply {
                max = 100
                progress = 50
            })
        }

        scroll.addView(controls)
        root.addView(scroll)

        setContentView(root)
    }
}
