package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NotificationsActivity : AppCompatActivity() {

    lateinit var chips: Array<TextView>
    lateinit var dupRow: LinearLayout
    lateinit var urgentRow: LinearLayout
    lateinit var annRow: LinearLayout
    lateinit var divider1: View
    lateinit var divider2: View
    lateinit var todayLabel: TextView
    lateinit var todayCard: LinearLayout
    lateinit var yesterdayLabel: TextView
    lateinit var yesterdayCard: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        var moreBtn = findViewById<ImageView>(R.id.moreBtn)
        var syncRow = findViewById<LinearLayout>(R.id.syncRow)
        var dupRowDot = findViewById<View>(R.id.dupRowDot)
        var urgentRowDot = findViewById<View>(R.id.urgentRowDot)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var navMore = findViewById<LinearLayout>(R.id.navMore)
        dupRow = findViewById(R.id.dupRow)
        urgentRow = findViewById(R.id.urgentRow)
        annRow = findViewById(R.id.annRow)
        divider1 = findViewById(R.id.divider1)
        divider2 = findViewById(R.id.divider2)
        todayLabel = findViewById(R.id.todayLabel)
        todayCard = findViewById(R.id.todayCard)
        yesterdayLabel = findViewById(R.id.yesterdayLabel)
        yesterdayCard = findViewById(R.id.yesterdayCard)

        chips = arrayOf(
            findViewById<TextView>(R.id.chipAll),
            findViewById<TextView>(R.id.chipUrgent),
            findViewById<TextView>(R.id.chipDuplicates),
            findViewById<TextView>(R.id.chipAnnouncements)
        )

        for (i in 0..3) {
            chips[i].setOnClickListener {
                showType(i)
            }
        }

        dupRow.setOnClickListener {
            dupRowDot.visibility = View.INVISIBLE
            var intent = Intent(this, DuplicateActivity::class.java)
            startActivity(intent)
        }

        urgentRow.setOnClickListener {
            urgentRowDot.visibility = View.INVISIBLE
            var intent = Intent(this, FamilyDetailActivity::class.java)
            intent.putExtra("token", "042")
            startActivity(intent)
        }

        annRow.setOnClickListener {
            var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
            if (prefs.getString("role", "volunteer") == "coordinator") {
                var intent = Intent(this, AnnouncementActivity::class.java)
                startActivity(intent)
            }
        }

        syncRow.setOnClickListener {
            var intent = Intent(this, SyncActivity::class.java)
            startActivity(intent)
        }

        moreBtn.setOnClickListener {
            dupRowDot.visibility = View.INVISIBLE
            urgentRowDot.visibility = View.INVISIBLE
            Toast.makeText(this, getString(R.string.marked_read), Toast.LENGTH_SHORT).show()
        }

        navHome.setOnClickListener {
            var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
            var intent = Intent(this, VolunteerHomeActivity::class.java)
            if (prefs.getString("role", "volunteer") == "coordinator") {
                intent = Intent(this, DashboardActivity::class.java)
            }
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        navFamilies.setOnClickListener {
            var intent = Intent(this, FamiliesActivity::class.java)
            startActivity(intent)
            finish()
        }

        navHandover.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
        }

        navMore.setOnClickListener {
            var intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun showType(index: Int) {
        for (i in 0..3) {
            if (i == index) {
                chips[i].setBackgroundResource(R.drawable.bg_chip_on)
                chips[i].setTextColor(getColor(R.color.white))
                chips[i].setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_white, 0, 0, 0)
            } else {
                chips[i].setBackgroundResource(R.drawable.bg_chip)
                chips[i].setTextColor(getColor(R.color.text_dark))
                chips[i].setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0)
            }
        }

        dupRow.visibility = View.GONE
        urgentRow.visibility = View.GONE
        annRow.visibility = View.GONE
        divider1.visibility = View.GONE
        divider2.visibility = View.GONE
        todayLabel.visibility = View.VISIBLE
        todayCard.visibility = View.VISIBLE
        yesterdayLabel.visibility = View.GONE
        yesterdayCard.visibility = View.GONE

        if (index == 0) {
            dupRow.visibility = View.VISIBLE
            urgentRow.visibility = View.VISIBLE
            annRow.visibility = View.VISIBLE
            divider1.visibility = View.VISIBLE
            divider2.visibility = View.VISIBLE
            yesterdayLabel.visibility = View.VISIBLE
            yesterdayCard.visibility = View.VISIBLE
        } else if (index == 1) {
            urgentRow.visibility = View.VISIBLE
        } else if (index == 2) {
            dupRow.visibility = View.VISIBLE
        } else {
            annRow.visibility = View.VISIBLE
        }
    }
}
