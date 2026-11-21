package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class ChooseItemsActivity : AppCompatActivity() {

    var hasPhoto = false
    var token = ""
    var name = ""
    var counts = arrayOf(1, 1, 1, 1)
    lateinit var checks: Array<CheckBox>
    lateinit var cards: Array<LinearLayout>
    lateinit var saveBtn: TextView
    lateinit var photoNote: LinearLayout
    lateinit var photo: ImageView
    lateinit var photoHint: LinearLayout
    lateinit var retake: LinearLayout

    var cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            photo.setImageBitmap(bitmap)
            photo.visibility = View.VISIBLE
            retake.visibility = View.VISIBLE
            photoHint.visibility = View.GONE
            hasPhoto = true
            updateSave()
        }
    }

    var receivedLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            var item = it.data?.getStringExtra("item")
            var i = 2
            if (item == "medicine") {
                i = 3
            }
            checks[i].isChecked = true
            showCard(i)
            updateSave()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_choose_items)

        var back = findViewById<ImageView>(R.id.back)
        var subtitle = findViewById<TextView>(R.id.subtitle)
        var photoBox = findViewById<RelativeLayout>(R.id.photoBox)
        saveBtn = findViewById(R.id.saveBtn)
        photoNote = findViewById(R.id.photoNote)
        photo = findViewById(R.id.photo)
        photoHint = findViewById(R.id.photoHint)
        retake = findViewById(R.id.retake)

        var tokenExtra = intent.getStringExtra("token")
        var nameExtra = intent.getStringExtra("name")
        if (tokenExtra != null) {
            token = tokenExtra
        } else {
            token = "041"
        }
        if (nameExtra != null) {
            name = nameExtra
        } else {
            name = "Muhammad Aslam"
        }
        subtitle.text = getString(R.string.token_and_name, token, name)

        checks = arrayOf(
            findViewById<CheckBox>(R.id.tentCheck),
            findViewById<CheckBox>(R.id.hygieneCheck),
            findViewById<CheckBox>(R.id.rationCheck),
            findViewById<CheckBox>(R.id.medicineCheck)
        )
        cards = arrayOf(
            findViewById<LinearLayout>(R.id.tentCard),
            findViewById<LinearLayout>(R.id.hygieneCard),
            findViewById<LinearLayout>(R.id.rationCard),
            findViewById<LinearLayout>(R.id.medicineCard)
        )
        var minus = arrayOf(
            findViewById<ImageView>(R.id.tentMinus),
            findViewById<ImageView>(R.id.hygieneMinus),
            findViewById<ImageView>(R.id.rationMinus),
            findViewById<ImageView>(R.id.medicineMinus)
        )
        var plus = arrayOf(
            findViewById<ImageView>(R.id.tentPlus),
            findViewById<ImageView>(R.id.hygienePlus),
            findViewById<ImageView>(R.id.rationPlus),
            findViewById<ImageView>(R.id.medicinePlus)
        )
        var qty = arrayOf(
            findViewById<TextView>(R.id.tentQty),
            findViewById<TextView>(R.id.hygieneQty),
            findViewById<TextView>(R.id.rationQty),
            findViewById<TextView>(R.id.medicineQty)
        )
        for (i in 0..3) {
            cards[i].setOnClickListener {
                if (i >= 2 && !checks[i].isChecked) {
                    var intent = Intent(this, AlreadyReceivedActivity::class.java)
                    if (i == 2) {
                        intent.putExtra("item", "ration")
                    } else {
                        intent.putExtra("item", "medicine")
                    }
                    intent.putExtra("token", token)
                    intent.putExtra("name", name)
                    receivedLauncher.launch(intent)
                } else {
                    checks[i].isChecked = !checks[i].isChecked
                    showCard(i)
                    updateSave()
                }
            }

            minus[i].setOnClickListener {
                if (counts[i] > 1) {
                    counts[i] = counts[i] - 1
                    qty[i].text = counts[i].toString()
                }
            }

            plus[i].setOnClickListener {
                if (counts[i] < 5) {
                    counts[i] = counts[i] + 1
                    qty[i].text = counts[i].toString()
                }
            }
        }

        photoBox.setOnClickListener {
            cameraLauncher.launch(null)
        }

        retake.setOnClickListener {
            cameraLauncher.launch(null)
        }

        saveBtn.setOnClickListener {
            if (countChecked() == 0) {
                Toast.makeText(this, getString(R.string.pick_one_item), Toast.LENGTH_SHORT).show()
            } else if (!hasPhoto) {
                Toast.makeText(this, getString(R.string.add_photo_to_save), Toast.LENGTH_SHORT).show()
            } else {
                var intent = Intent(this, HandoverSavedActivity::class.java)
                intent.putExtra("token", token)
                intent.putExtra("name", name)
                var keys = arrayOf("tent", "hygiene", "ration", "medicine")
                for (i in 0..3) {
                    if (checks[i].isChecked) {
                        intent.putExtra(keys[i], counts[i])
                    }
                }
                startActivity(intent)

                setResult(RESULT_OK)
                finish()
            }
        }

        back.setOnClickListener {
            finish()
        }

        updateSave()
    }

    fun showCard(i: Int) {
        if (i >= 2) {
            if (checks[i].isChecked) {
                cards[i].setBackgroundResource(R.drawable.bg_card_checked)
            } else {
                cards[i].setBackgroundResource(R.drawable.bg_card_warning)
            }
        } else {
            if (checks[i].isChecked) {
                cards[i].setBackgroundResource(R.drawable.bg_card_checked)
            } else {
                cards[i].setBackgroundResource(R.drawable.bg_card)
            }
        }
    }

    fun countChecked(): Int {
        var count = 0
        for (check in checks) {
            if (check.isChecked) {
                count = count + 1
            }
        }
        return count
    }

    fun updateSave() {
        var count = countChecked()
        if (count == 1) {
            saveBtn.text = getString(R.string.save_handover_one)
        } else {
            saveBtn.text = getString(R.string.save_handover, count)
        }

        if (count > 0 && hasPhoto) {
            saveBtn.backgroundTintList = getColorStateList(R.color.green)
        } else {
            saveBtn.backgroundTintList = getColorStateList(R.color.green_faded)
        }

        if (hasPhoto) {
            photoNote.visibility = View.GONE
        } else {
            photoNote.visibility = View.VISIBLE
        }
    }
}
