package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchActivity : AppCompatActivity() {

    var all = ArrayList<Family>()
    var shown = ArrayList<Family>()
    lateinit var adapter: FamilyAdapter
    lateinit var searchText: EditText
    lateinit var matchCount: TextView
    lateinit var chipUrgent: TextView
    lateinit var chipNotServed: TextView
    lateinit var chipMalana: TextView
    lateinit var chipJhok: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        var back = findViewById<ImageView>(R.id.back)
        var clearSearch = findViewById<ImageView>(R.id.clearSearch)
        var clearFilters = findViewById<TextView>(R.id.clearFilters)
        var rv = findViewById<RecyclerView>(R.id.rv)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)
        var navMore = findViewById<LinearLayout>(R.id.navMore)
        searchText = findViewById(R.id.searchText)
        matchCount = findViewById(R.id.matchCount)
        chipUrgent = findViewById(R.id.chipUrgent)
        chipNotServed = findViewById(R.id.chipNotServed)
        chipMalana = findViewById(R.id.chipMalana)
        chipJhok = findViewById(R.id.chipJhok)

        all = getSampleFamilies()
        adapter = FamilyAdapter(shown, this)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        search()

        searchText.requestFocus()
        searchText.doAfterTextChanged {
            search()
        }

        chipUrgent.setOnClickListener {
            toggleChip(chipUrgent)
        }
        chipNotServed.setOnClickListener {
            toggleChip(chipNotServed)
        }
        chipMalana.setOnClickListener {
            toggleChip(chipMalana)
        }
        chipJhok.setOnClickListener {
            toggleChip(chipJhok)
        }

        clearSearch.setOnClickListener {
            searchText.setText("")
        }

        clearFilters.setOnClickListener {
            setChip(chipUrgent, false)
            setChip(chipNotServed, false)
            setChip(chipMalana, false)
            setChip(chipJhok, false)
            search()
        }

        back.setOnClickListener {
            finish()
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

        navFamilies.setOnClickListener {
            finish()
        }

        navMore.setOnClickListener {
            var intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun toggleChip(chip: TextView) {
        setChip(chip, !chip.isSelected)
        search()
    }

    fun setChip(chip: TextView, on: Boolean) {
        chip.isSelected = on
        if (on) {
            chip.setBackgroundResource(R.drawable.bg_chip_on)
            chip.setTextColor(getColor(R.color.white))
            chip.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_white, 0, 0, 0)
        } else {
            chip.setBackgroundResource(R.drawable.bg_chip)
            chip.setTextColor(getColor(R.color.text_dark))
            chip.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0)
        }
    }

    fun search() {
        var query = searchText.text.toString().trim().lowercase()
        shown.clear()

        for (family in all) {
            var ok = true

            if (query.isNotEmpty()) {
                if (!family.name.lowercase().contains(query) && !family.cnic.contains(query) && !family.token.contains(query) && !family.area.lowercase().contains(query)) {
                    ok = false
                }
            }
            if (chipUrgent.isSelected && family.urgency == "normal") {
                ok = false
            }
            if (chipNotServed.isSelected && family.status != "waiting") {
                ok = false
            }
            if (chipMalana.isSelected && !chipJhok.isSelected && family.area != "Basti Malana") {
                ok = false
            }
            if (chipJhok.isSelected && !chipMalana.isSelected && family.area != "Basti Jhok") {
                ok = false
            }
            if (chipMalana.isSelected && chipJhok.isSelected && family.area == "Kot Addu city") {
                ok = false
            }

            if (ok) {
                shown.add(family)
            }
        }

        adapter.notifyDataSetChanged()
        if (shown.size == 1) {
            matchCount.text = getString(R.string.one_family_match)
        } else {
            matchCount.text = getString(R.string.families_match, shown.size)
        }
    }
}
