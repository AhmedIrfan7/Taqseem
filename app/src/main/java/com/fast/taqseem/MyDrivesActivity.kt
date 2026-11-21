package com.fast.taqseem

import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyDrivesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_drives)

        var upcomingCard = findViewById<RelativeLayout>(R.id.upcomingCard)
        var completedCard = findViewById<RelativeLayout>(R.id.completedCard)

        upcomingCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_upcoming), Toast.LENGTH_SHORT).show()
        }

        completedCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_completed), Toast.LENGTH_SHORT).show()
        }
    }
}
