package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HandoverSavedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_handover_saved)

        var close = findViewById<ImageView>(R.id.close)
        var subtitle = findViewById<TextView>(R.id.subtitle)
        var nextFamilyBtn = findViewById<TextView>(R.id.nextFamilyBtn)
        var doneBtn = findViewById<TextView>(R.id.doneBtn)

        var token = intent.getStringExtra("token")
        var name = intent.getStringExtra("name")
        subtitle.text = getString(R.string.token_and_name, token, name)

        var blocks = arrayOf(
            findViewById<LinearLayout>(R.id.tentBlock),
            findViewById<LinearLayout>(R.id.hygieneBlock),
            findViewById<LinearLayout>(R.id.rationBlock),
            findViewById<LinearLayout>(R.id.medicineBlock)
        )
        var qtys = arrayOf(
            findViewById<TextView>(R.id.tentQty),
            findViewById<TextView>(R.id.hygieneQty),
            findViewById<TextView>(R.id.rationQty),
            findViewById<TextView>(R.id.medicineQty)
        )
        var keys = arrayOf("tent", "hygiene", "ration", "medicine")

        for (i in 0..3) {
            var qty = intent.getIntExtra(keys[i], 0)
            if (qty > 0) {
                blocks[i].visibility = View.VISIBLE
                qtys[i].text = getString(R.string.times_qty, qty)
            } else {
                blocks[i].visibility = View.GONE
            }
        }

        nextFamilyBtn.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        doneBtn.setOnClickListener {
            goHome()
        }

        close.setOnClickListener {
            goHome()
        }
    }

    fun goHome() {
        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        var intent = Intent(this, VolunteerHomeActivity::class.java)
        if (prefs.getString("role", "volunteer") == "coordinator") {
            intent = Intent(this, DashboardActivity::class.java)
        }
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}
