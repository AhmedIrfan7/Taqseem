package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FamiliesActivity : AppCompatActivity() {

    var all = ArrayList<Family>()
    var shown = ArrayList<Family>()
    lateinit var adapter: FamilyAdapter
    lateinit var chips: Array<TextView>
    lateinit var sortLabel: TextView

    var filterLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            var tokens = it.data?.getStringArrayListExtra("tokens")
            var sortName = it.data?.getStringExtra("sortName")

            for (chip in chips) {
                chip.setBackgroundResource(R.drawable.bg_chip)
                chip.setTextColor(getColor(R.color.text_dark))
                chip.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0)
            }

            shown.clear()
            if (tokens != null) {
                for (token in tokens) {
                    for (family in all) {
                        if (family.token == token) {
                            shown.add(family)
                        }
                    }
                }
            }
            adapter.notifyDataSetChanged()
            sortLabel.text = sortName
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_families)

        var rv = findViewById<RecyclerView>(R.id.rv)
        var sortBtn = findViewById<LinearLayout>(R.id.sortBtn)
        var searchBar = findViewById<LinearLayout>(R.id.searchBar)
        var filterBtn = findViewById<ImageView>(R.id.filterBtn)
        var registerBtn = findViewById<LinearLayout>(R.id.registerBtn)
        var more = findViewById<ImageView>(R.id.more)
        sortLabel = findViewById(R.id.sortLabel)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var navMore = findViewById<LinearLayout>(R.id.navMore)

        chips = arrayOf(
            findViewById<TextView>(R.id.chipAll),
            findViewById<TextView>(R.id.chipUrgent),
            findViewById<TextView>(R.id.chipNotServed),
            findViewById<TextView>(R.id.chipPartly)
        )

        all = getSampleFamilies()

        for (family in all) {
            shown.add(family)
        }

        adapter = FamilyAdapter(shown, this)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        var filter = intent.getIntExtra("filter", 0)
        if (filter > 0) {
            selectChip(filter)
        }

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

        more.setOnClickListener {
            var intent = Intent(this, SyncActivity::class.java)
            startActivity(intent)
        }

        registerBtn.setOnClickListener {
            var intent = Intent(this, RegisterFamilyActivity::class.java)
            startActivity(intent)
        }

        searchBar.setOnClickListener {
            var intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }

        filterBtn.setOnClickListener {
            var intent = Intent(this, FiltersActivity::class.java)
            filterLauncher.launch(intent)
        }

        sortBtn.setOnClickListener {
            var intent = Intent(this, FiltersActivity::class.java)
            filterLauncher.launch(intent)
        }

        navHandover.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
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
