package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RelativeLayout
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)
        var bell = findViewById<RelativeLayout>(R.id.bell)
        var navMore = findViewById<LinearLayout>(R.id.navMore)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var liveChip = findViewById<LinearLayout>(R.id.liveChip)
        var duplicatesRow = findViewById<LinearLayout>(R.id.duplicatesRow)
        var cards = arrayOf(
            findViewById<LinearLayout>(R.id.registeredCard),
            findViewById<LinearLayout>(R.id.servedCard),
            findViewById<LinearLayout>(R.id.waitingCard),
            findViewById<LinearLayout>(R.id.urgentCard),
            findViewById<LinearLayout>(R.id.urgentRow)
        )

        navFamilies.setOnClickListener {
            var intent = Intent(this, FamiliesActivity::class.java)
            startActivity(intent)
        }

        for (card in cards) {
            card.setOnClickListener {
                var intent = Intent(this, FamiliesActivity::class.java)
                startActivity(intent)
            }
        }

        navMore.setOnClickListener {
            var intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        navHandover.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
        }

        liveChip.setOnClickListener {
            var intent = Intent(this, SyncActivity::class.java)
            startActivity(intent)
        }

        duplicatesRow.setOnClickListener {
            var intent = Intent(this, DuplicateActivity::class.java)
            startActivity(intent)
        }

        bell.setOnClickListener {
            var intent = Intent(this, NotificationsActivity::class.java)
            startActivity(intent)
        }
    }
}
