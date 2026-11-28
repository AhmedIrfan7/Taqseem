package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VolunteerHomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_volunteer_home)

        startAutoSync(this)

        var userName = findViewById<TextView>(R.id.userName)
        var driveSwitch = findViewById<LinearLayout>(R.id.driveSwitch)
        var bell = findViewById<RelativeLayout>(R.id.bell)
        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)
        var navMore = findViewById<LinearLayout>(R.id.navMore)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var seeAll = findViewById<TextView>(R.id.seeAll)
        var statsCard = findViewById<LinearLayout>(R.id.statsCard)
        var handoutCard = findViewById<LinearLayout>(R.id.handoutCard)
        var registerCard = findViewById<LinearLayout>(R.id.registerCard)
        var offlineBanner = findViewById<LinearLayout>(R.id.offlineBanner)
        var recentRows = arrayOf(
            findViewById<LinearLayout>(R.id.recent1),
            findViewById<LinearLayout>(R.id.recent2),
            findViewById<LinearLayout>(R.id.recent3)
        )
        var recentTokens = arrayOf("042", "041", "040")

        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        var name = prefs.getString("name", "")
        if (name != null && name.isNotEmpty()) {
            userName.text = name.split(" ")[0]
        }

        driveSwitch.setOnClickListener {
            var intent = Intent(this, JoinDriveActivity::class.java)
            startActivity(intent)
        }

        navFamilies.setOnClickListener {
            var intent = Intent(this, FamiliesActivity::class.java)
            startActivity(intent)
        }

        seeAll.setOnClickListener {
            var intent = Intent(this, FamiliesActivity::class.java)
            startActivity(intent)
        }

        statsCard.setOnClickListener {
            var intent = Intent(this, FamiliesActivity::class.java)
            startActivity(intent)
        }

        navMore.setOnClickListener {
            var intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        navHandover.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
        }

        handoutCard.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
        }

        registerCard.setOnClickListener {
            var intent = Intent(this, RegisterFamilyActivity::class.java)
            startActivity(intent)
        }

        for (i in 0..2) {
            recentRows[i].setOnClickListener {
                var intent = Intent(this, FamilyDetailActivity::class.java)
                intent.putExtra("token", recentTokens[i])
                startActivity(intent)
            }
        }

        offlineBanner.setOnClickListener {
            var intent = Intent(this, SyncActivity::class.java)
            startActivity(intent)
        }

        bell.setOnClickListener {
            var intent = Intent(this, NotificationsActivity::class.java)
            startActivity(intent)
        }
    }
}
