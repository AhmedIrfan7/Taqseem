package com.fast.taqseem

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class FamilyDetailActivity : AppCompatActivity() {

    var itemsLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_family_detail)

        var back = findViewById<ImageView>(R.id.back)
        var editBtn = findViewById<ImageView>(R.id.editBtn)
        var moreBtn = findViewById<ImageView>(R.id.moreBtn)
        var photoLabel = findViewById<TextView>(R.id.photoLabel)
        var token = findViewById<TextView>(R.id.token)
        var name = findViewById<TextView>(R.id.name)
        var urgencyTag = findViewById<TextView>(R.id.urgencyTag)
        var statusTag = findViewById<TextView>(R.id.statusTag)
        var cnic = findViewById<TextView>(R.id.cnic)
        var phone = findViewById<TextView>(R.id.phone)
        var members = findViewById<TextView>(R.id.members)
        var area = findViewById<TextView>(R.id.area)
        var callBtn = findViewById<ImageView>(R.id.callBtn)
        var itemsCount = findViewById<TextView>(R.id.itemsCount)
        var historyCard = findViewById<LinearLayout>(R.id.historyCard)
        var noHistory = findViewById<TextView>(R.id.noHistory)
        var history1Title = findViewById<TextView>(R.id.history1Title)
        var history1When = findViewById<TextView>(R.id.history1When)
        var history2Title = findViewById<TextView>(R.id.history2Title)
        var history2When = findViewById<TextView>(R.id.history2When)
        var history2Status = findViewById<ImageView>(R.id.history2Status)
        var recordBtn = findViewById<TextView>(R.id.recordBtn)

        var family = Family("041", "Muhammad Aslam", "35302-1234567-1", "Basti Malana", 6, "high", "partly", true)
        var tokenExtra = intent.getStringExtra("token")
        var isNew = intent.getBooleanExtra("isNew", false)

        if (isNew) {
            family = Family(tokenExtra.toString(), intent.getStringExtra("name").toString(), intent.getStringExtra("cnic").toString(), intent.getStringExtra("area").toString(), intent.getIntExtra("members", 1), intent.getStringExtra("urgency").toString(), "waiting", false)
            photoLabel.text = getString(R.string.photo_saved)
        } else if (tokenExtra != null) {
            for (f in getSampleFamilies()) {
                if (f.token == tokenExtra) {
                    family = f
                }
            }
        }

        token.text = family.token
        name.text = family.name
        cnic.text = family.cnic
        phone.text = getString(R.string.sample_phone)
        members.text = getString(R.string.people_count, family.members)
        area.text = areaName(this, family.area)

        if (family.urgency == "critical") {
            urgencyTag.text = getString(R.string.critical)
            urgencyTag.setTextColor(getColor(R.color.red))
            urgencyTag.backgroundTintList = getColorStateList(R.color.red_soft)
        } else if (family.urgency == "high") {
            urgencyTag.text = getString(R.string.high)
            urgencyTag.setTextColor(getColor(R.color.orange))
            urgencyTag.backgroundTintList = getColorStateList(R.color.orange_soft)
        } else {
            urgencyTag.visibility = View.GONE
        }

        if (family.status == "served") {
            statusTag.text = getString(R.string.fully_served)
            statusTag.setTextColor(getColor(R.color.success))
            statusTag.backgroundTintList = getColorStateList(R.color.success_soft)
        } else if (family.status == "partly") {
            statusTag.text = getString(R.string.partly_served)
            statusTag.setTextColor(getColor(R.color.blue))
            statusTag.backgroundTintList = getColorStateList(R.color.blue_soft)
        } else {
            statusTag.text = getString(R.string.waiting)
            statusTag.setTextColor(getColor(R.color.amber))
            statusTag.backgroundTintList = getColorStateList(R.color.amber_soft)
        }

        if (family.status == "waiting") {
            historyCard.visibility = View.GONE
            noHistory.visibility = View.VISIBLE
            itemsCount.text = getString(R.string.items_of_4, 0)
        } else {
            history1Title.text = getString(R.string.item_times, getString(R.string.ration_bag), 1)
            history1When.text = getString(R.string.ration_record)
            history2Title.text = getString(R.string.item_times, getString(R.string.medicine_kit), 1)
            history2When.text = getString(R.string.medicine_record)
            if (family.status == "served") {
                itemsCount.text = getString(R.string.items_of_4, 4)
            } else {
                itemsCount.text = getString(R.string.items_of_4, 2)
                history2Status.setImageResource(R.drawable.ic_cloud_off)
                history2Status.imageTintList = getColorStateList(R.color.amber)
            }
        }

        callBtn.setOnClickListener {
            var intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+923012345678")
            startActivity(intent)
        }

        editBtn.setOnClickListener {
            Toast.makeText(this, getString(R.string.edit_family_note), Toast.LENGTH_SHORT).show()
        }

        moreBtn.setOnClickListener {
            var intent = Intent(Intent.ACTION_SEND)
            intent.setType("text/plain")
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_family_text, family.token, family.name))
            startActivity(intent)
        }

        recordBtn.setOnClickListener {
            var intent = Intent(this, ChooseItemsActivity::class.java)
            intent.putExtra("token", family.token)
            intent.putExtra("name", family.name)
            itemsLauncher.launch(intent)
        }

        back.setOnClickListener {
            finish()
        }
    }
}
