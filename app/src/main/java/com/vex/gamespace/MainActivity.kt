package com.vex.gamespace

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "VEX GAME SPACE"
            textSize = 28f
            setTextColor(0xFFFFFFFF.toInt())
        }
        layout.addView(title)

        val pm = packageManager
        val apps = pm.getInstalledApplications(PackageManager.GET_META_DATA)
        for (app in apps) {
            if ((app.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) == 0) {
                val btn = Button(this).apply {
                    text = pm.getApplicationLabel(app).toString()
                    setOnClickListener {
                        val intent = pm.getLaunchIntentForPackage(app.packageName)
                        if (intent != null) startActivity(intent)
                    }
                }
                layout.addView(btn)
            }
        }

        val scroll = ScrollView(this)
        scroll.addView(layout)
        scroll.setBackgroundColor(0xFF111111.toInt())
        setContentView(scroll)
    }
}
