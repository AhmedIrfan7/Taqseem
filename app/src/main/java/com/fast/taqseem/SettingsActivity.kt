package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        var lang = prefs.getString("lang", "en")
        var role = prefs.getString("role", "volunteer")

        var avatar = findViewById<TextView>(R.id.avatar)
        var profileName = findViewById<TextView>(R.id.profileName)
        var profileEmail = findViewById<TextView>(R.id.profileEmail)
        var roleTag = findViewById<TextView>(R.id.roleTag)
        var editProfile = findViewById<ImageView>(R.id.editProfile)
        var currentDrive = findViewById<LinearLayout>(R.id.currentDrive)
        var volunteersRow = findViewById<LinearLayout>(R.id.volunteersRow)
        var storageRow = findViewById<LinearLayout>(R.id.storageRow)
        var announcementRow = findViewById<LinearLayout>(R.id.announcementRow)
        var announcementDivider = findViewById<View>(R.id.announcementDivider)
        var langEn = findViewById<TextView>(R.id.langEn)
        var langUr = findViewById<TextView>(R.id.langUr)
        var photosSwitch = findViewById<Switch>(R.id.photosSwitch)
        var notificationsSwitch = findViewById<Switch>(R.id.notificationsSwitch)
        var logoutRow = findViewById<LinearLayout>(R.id.logoutRow)
        var navHome = findViewById<LinearLayout>(R.id.navHome)
        var navHandover = findViewById<LinearLayout>(R.id.navHandover)
        var navFamilies = findViewById<LinearLayout>(R.id.navFamilies)

        var name = prefs.getString("name", "")
        var email = prefs.getString("email", "")
        if (name != null && name.isNotEmpty()) {
            profileName.text = name
            var words = name.split(" ")
            var initials = words[0].substring(0, 1)
            if (words.size > 1 && words[1].isNotEmpty()) {
                initials = initials + words[1].substring(0, 1)
            }
            avatar.text = initials.uppercase()
        }
        if (email != null && email.isNotEmpty()) {
            profileEmail.text = email
        }

        if (role == "volunteer") {
            announcementRow.visibility = View.GONE
            announcementDivider.visibility = View.GONE
            roleTag.text = getString(R.string.volunteer)
            roleTag.setTextColor(getColor(R.color.green))
            roleTag.backgroundTintList = getColorStateList(R.color.green_soft)
        }

        if (lang == "ur") {
            langEn.setBackgroundResource(0)
            langEn.setTextColor(getColor(R.color.text_muted))
            langUr.setBackgroundResource(R.drawable.bg_pill)
            langUr.setTextColor(getColor(R.color.text_dark))
        }

        photosSwitch.isChecked = prefs.getBoolean("photosOnData", true)
        notificationsSwitch.isChecked = prefs.getBoolean("notificationsOn", true)

        editProfile.setOnClickListener {
            Toast.makeText(this, getString(R.string.profile_note), Toast.LENGTH_SHORT).show()
        }

        currentDrive.setOnClickListener {
            var intent = Intent(this, JoinDriveActivity::class.java)
            if (role == "coordinator") {
                intent = Intent(this, MyDrivesActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
        }

        volunteersRow.setOnClickListener {
            var intent = Intent(this, VolunteersActivity::class.java)
            startActivity(intent)
        }

        announcementRow.setOnClickListener {
            var intent = Intent(this, AnnouncementActivity::class.java)
            startActivity(intent)
        }

        storageRow.setOnClickListener {
            var intent = Intent(this, SyncActivity::class.java)
            startActivity(intent)
        }

        langEn.setOnClickListener {
            if (lang != "en") {
                var editor = prefs.edit()
                editor.putString("lang", "en")
                editor.commit()
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("en"))
            }
        }

        langUr.setOnClickListener {
            if (lang != "ur") {
                var editor = prefs.edit()
                editor.putString("lang", "ur")
                editor.commit()
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("ur"))
            }
        }

        photosSwitch.setOnClickListener {
            var editor = prefs.edit()
            editor.putBoolean("photosOnData", photosSwitch.isChecked)
            editor.commit()
        }

        notificationsSwitch.setOnClickListener {
            var editor = prefs.edit()
            editor.putBoolean("notificationsOn", notificationsSwitch.isChecked)
            editor.commit()
        }

        logoutRow.setOnClickListener {
            var editor = prefs.edit()
            editor.putBoolean("loggedIn", false)
            editor.putBoolean("driveJoined", false)
            editor.commit()

            var intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        navHandover.setOnClickListener {
            var intent = Intent(this, HandoutActivity::class.java)
            startActivity(intent)
        }

        navHome.setOnClickListener {
            var intent = Intent(this, VolunteerHomeActivity::class.java)
            if (role == "coordinator") {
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
    }
}
