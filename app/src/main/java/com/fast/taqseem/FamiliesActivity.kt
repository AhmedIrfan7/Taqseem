package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FamiliesActivity : AppCompatActivity() {

    var all = ArrayList<Family>()
    var shown = ArrayList<Family>()
    lateinit var adapter: FamilyAdapter
    lateinit var chips: Array<TextView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_families)

        var rv = findViewById<RecyclerView>(R.id.rv)
        var sortBtn = findViewById<LinearLayout>(R.id.sortBtn)
        var sortLabel = findViewById<TextView>(R.id.sortLabel)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navMore = findViewById<LinearLayout>(R.id.navMore)

        chips = arrayOf(
            findViewById<TextView>(R.id.chipAll),
            findViewById<TextView>(R.id.chipUrgent),
            findViewById<TextView>(R.id.chipNotServed),
            findViewById<TextView>(R.id.chipPartly)
        )

        all.add(Family("042", "Zubaida Bibi", "35302-1234567-4", "Basti Malana", 7, "critical", "waiting", false))
        all.add(Family("041", "Muhammad Aslam", "35302-1234567-1", "Basti Malana", 6, "high", "partly", true))
        all.add(Family("040", "Ghulam Rasool", "35302-7654321-8", "Basti Jhok", 4, "normal", "waiting", false))
        all.add(Family("039", "Nasreen Akhtar", "35302-4455667-2", "Basti Jhok", 5, "high", "waiting", true))
        all.add(Family("038", "Allah Ditta", "35302-9988776-5", "Kot Addu city", 9, "normal", "served", true))
        all.add(Family("037", "Rukhsana Parveen", "35302-1122334-6", "Basti Malana", 3, "normal", "partly", true))
        all.add(Family("036", "Muhammad Riaz", "35302-5566778-3", "Basti Jhok", 6, "critical", "partly", true))
        all.add(Family("035", "Kaneez Fatima", "35302-6677889-0", "Kot Addu city", 5, "normal", "served", true))
        all.add(Family("034", "Ghulam Fareed", "35302-3344556-7", "Basti Malana", 8, "high", "waiting", true))
        all.add(Family("029", "Shazia Bibi", "35302-2233445-9", "Basti Jhok", 5, "high", "waiting", true))
        all.add(Family("017", "Sakina Bibi", "35302-8899001-5", "Basti Malana", 8, "critical", "waiting", true))

        for (family in all) {
            shown.add(family)
        }

        adapter = FamilyAdapter(shown, this)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        chips[0].setOnClickListener {
            selectChip(0)
        }
        chips[1].setOnClickListener {
            selectChip(1)
        }
        chips[2].setOnClickListener {
            selectChip(2)
        }
        chips[3].setOnClickListener {
            selectChip(3)
        }

        var newestFirst = true
        sortBtn.setOnClickListener {
            shown.reverse()
            adapter.notifyDataSetChanged()
            if (newestFirst) {
                sortLabel.text = getString(R.string.oldest_first)
                newestFirst = false
            } else {
                sortLabel.text = getString(R.string.newest_first)
                newestFirst = true
            }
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

        navMore.setOnClickListener {
            var intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun selectChip(index: Int) {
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

        shown.clear()
        for (family in all) {
            if (index == 0) {
                shown.add(family)
            } else if (index == 1 && family.urgency != "normal") {
                shown.add(family)
            } else if (index == 2 && family.status == "waiting") {
                shown.add(family)
            } else if (index == 3 && family.status == "partly") {
                shown.add(family)
            }
        }
        adapter.notifyDataSetChanged()
    }
}
