package com.fast.taqseem

import android.os.Bundle
import android.widget.ImageView
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class SyncActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sync)

        var back = findViewById<ImageView>(R.id.back)
        var photosSwitch = findViewById<Switch>(R.id.photosSwitch)

        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        photosSwitch.isChecked = prefs.getBoolean("photosOnData", true)

        photosSwitch.setOnClickListener {
            var editor = prefs.edit()
            editor.putBoolean("photosOnData", photosSwitch.isChecked)
            editor.commit()
        }

        back.setOnClickListener {
            finish()
        }
    }
}
