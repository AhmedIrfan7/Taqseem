package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class VolunteersActivity : AppCompatActivity() {

    var all = ArrayList<Volunteer>()
    var shown = ArrayList<Volunteer>()
    var filter = 0
    lateinit var adapter: VolunteerAdapter
    lateinit var searchText: EditText
    lateinit var chips: Array<TextView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_volunteers)

        var back = findViewById<ImageView>(R.id.back)
        var searchBtn = findViewById<ImageView>(R.id.searchBtn)
        var shareBtn = findViewById<LinearLayout>(R.id.shareBtn)
        var rv = findViewById<RecyclerView>(R.id.rv)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var navMore = findViewById<LinearLayout>(R.id.navMore)
        searchText = findViewById(R.id.searchText)

        chips = arrayOf(
            findViewById<TextView>(R.id.chipAll),
            findViewById<TextView>(R.id.chipActive),
            findViewById<TextView>(R.id.chipPending)
        )

        all.add(Volunteer("Ahmed Irfan", "AI", 0, 0, true, "10:40", 0, true, 0))
        all.add(Volunteer("Muhammad Bilal", "MB", 24, 31, false, "10:44", 0, true, 1))
        all.add(Volunteer("Shahzad Ahmed", "SA", 19, 22, false, "10:12", 0, true, 2))
        all.add(Volunteer("Hamza Malik", "HM", 17, 12, false, "", 5, true, 3))
        all.add(Volunteer("Ayesha Khan", "AK", 15, 20, false, "09:58", 0, true, 4))
        all.add(Volunteer("Fatima Noor", "FN", 9, 6, false, "", 2, true, 0))
        all.add(Volunteer("Usman Tariq", "UT", 8, 11, false, "09:40", 0, true, 1))
        all.add(Volunteer("Zainab Ali", "ZA", 7, 9, false, "09:31", 0, true, 2))
        all.add(Volunteer("Imran Shah", "IS", 5, 4, false, "08:55", 0, false, 3))
        all.add(Volunteer("Sana Riaz", "SR", 4, 6, false, "08:20", 0, false, 4))
        all.add(Volunteer("Hira Javed", "HJ", 3, 2, false, "08:05", 0, false, 0))
        all.add(Volunteer("Bilal Hussain", "BH", 2, 1, false, "07:50", 0, false, 1))

        adapter = VolunteerAdapter(shown, this)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        showVolunteers()

        for (i in 0..2) {
            chips[i].setOnClickListener {
                if (filter == i + 1) {
                    filter = 0
                } else {
                    filter = i + 1
                }
                for (j in 0..2) {
                    if (filter == j + 1) {
                        chips[j].setBackgroundResource(R.drawable.bg_chip_on)
                        chips[j].setTextColor(getColor(R.color.white))
                    } else {
                        chips[j].setBackgroundResource(R.drawable.bg_chip)
                        chips[j].setTextColor(getColor(R.color.text_dark))
                    }
                }
                showVolunteers()
            }
        }

        searchBtn.setOnClickListener {
            if (searchText.visibility == View.VISIBLE) {
                searchText.setText("")
                searchText.visibility = View.GONE
            } else {
                searchText.visibility = View.VISIBLE
                searchText.requestFocus()
            }
        }

        searchText.doAfterTextChanged {
            showVolunteers()
        }

        shareBtn.setOnClickListener {
            var intent = Intent(Intent.ACTION_SEND)
            intent.setType("text/plain")
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_code_text))
            startActivity(intent)
        }

        back.setOnClickListener {
            finish()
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
            finish()
        }
    }

    fun showVolunteers() {
        var query = searchText.text.toString().trim().lowercase()
        shown.clear()
        for (volunteer in all) {
            var ok = true
            if (query.isNotEmpty() && !volunteer.name.lowercase().contains(query)) {
                ok = false
            }
            if (filter == 2 && !volunteer.activeToday) {
                ok = false
            }
            if (filter == 3 && volunteer.notUploaded == 0) {
                ok = false
            }
            if (ok) {
                shown.add(volunteer)
            }
        }
        adapter.notifyDataSetChanged()
    }
}
