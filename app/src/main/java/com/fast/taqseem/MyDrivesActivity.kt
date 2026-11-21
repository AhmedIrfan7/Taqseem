package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyDrivesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_drives)

        var upcomingCard = findViewById<RelativeLayout>(R.id.upcomingCard)
        var bell = findViewById<RelativeLayout>(R.id.bell)
        var completedCard = findViewById<RelativeLayout>(R.id.completedCard)
        var newDriveBtn = findViewById<LinearLayout>(R.id.newDriveBtn)
        var activeCard = findViewById<LinearLayout>(R.id.activeCard)

        activeCard.setOnClickListener {
            var intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        upcomingCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_upcoming), Toast.LENGTH_SHORT).show()
        }

        completedCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_completed), Toast.LENGTH_SHORT).show()
        }

        newDriveBtn.setOnClickListener {
            var intent = Intent(this, NewDriveActivity::class.java)
            startActivity(intent)
        }

        bell.setOnClickListener {
            var intent = Intent(this, NotificationsActivity::class.java)
            startActivity(intent)
        }
    }
}
