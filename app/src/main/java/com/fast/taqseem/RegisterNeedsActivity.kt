package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class RegisterNeedsActivity : AppCompatActivity() {

    var urgency = "normal"
    var hasPhoto = false
    lateinit var photo: ImageView
    lateinit var photoHint: LinearLayout
    lateinit var photoSaved: LinearLayout
    lateinit var retake: LinearLayout
    lateinit var photoError: TextView

    var cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            photo.setImageBitmap(bitmap)
            photo.visibility = View.VISIBLE
            photoSaved.visibility = View.VISIBLE
            retake.visibility = View.VISIBLE
            photoHint.visibility = View.GONE
            photoError.visibility = View.GONE
            hasPhoto = true
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_needs)

        var close = findViewById<ImageView>(R.id.close)
        var area = findViewById<EditText>(R.id.area)
        var areaError = findViewById<TextView>(R.id.areaError)
        var photoBox = findViewById<RelativeLayout>(R.id.photoBox)
        var saveBtn = findViewById<TextView>(R.id.saveBtn)
        photo = findViewById(R.id.photo)
        photoHint = findViewById(R.id.photoHint)
        photoSaved = findViewById(R.id.photoSaved)
        retake = findViewById(R.id.retake)
        photoError = findViewById(R.id.photoError)

        var needs = arrayOf(
            findViewById<TextView>(R.id.needFood),
            findViewById<TextView>(R.id.needShelter),
            findViewById<TextView>(R.id.needMedicine),
            findViewById<TextView>(R.id.needClothes),
            findViewById<TextView>(R.id.needWater),
            findViewById<TextView>(R.id.needBaby)
        )
        needs[0].isSelected = true
        needs[1].isSelected = true

        for (chip in needs) {
            chip.setOnClickListener {
                chip.isSelected = !chip.isSelected
                if (chip.isSelected) {
                    chip.setBackgroundResource(R.drawable.bg_chip_on)
                    chip.setTextColor(getColor(R.color.white))
                    chip.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_white, 0, 0, 0)
                } else {
                    chip.setBackgroundResource(R.drawable.bg_chip)
                    chip.setTextColor(getColor(R.color.text_dark))
                    chip.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0)
                }
            }
        }

        var options = arrayOf(
            findViewById<LinearLayout>(R.id.urgencyNormal),
            findViewById<LinearLayout>(R.id.urgencyHigh),
            findViewById<LinearLayout>(R.id.urgencyCritical)
        )
        var optionTexts = arrayOf(
            findViewById<TextView>(R.id.urgencyNormalText),
            findViewById<TextView>(R.id.urgencyHighText),
            findViewById<TextView>(R.id.urgencyCriticalText)
        )
        var levels = arrayOf("normal", "high", "critical")
        var selectedBacks = arrayOf(R.drawable.bg_urgency_normal, R.drawable.bg_urgency_high, R.drawable.bg_urgency_critical)
        var selectedColors = arrayOf(R.color.text_dark, R.color.orange, R.color.red)

        for (i in 0..2) {
            options[i].setOnClickListener {
                urgency = levels[i]
                for (j in 0..2) {
                    if (i == j) {
                        options[j].setBackgroundResource(selectedBacks[j])
                        optionTexts[j].setTextColor(getColor(selectedColors[j]))
                    } else {
                        options[j].setBackgroundResource(R.drawable.bg_input_normal)
                        optionTexts[j].setTextColor(getColor(R.color.text_dark))
                    }
                }
            }
        }
        options[0].performClick()

        photoBox.setOnClickListener {
            cameraLauncher.launch(null)
        }

        retake.setOnClickListener {
            cameraLauncher.launch(null)
        }

        saveBtn.setOnClickListener {
            var ok = true

            if (area.text.toString().trim().isEmpty()) {
                areaError.visibility = View.VISIBLE
                ok = false
            } else {
                areaError.visibility = View.GONE
            }

            if (!hasPhoto) {
                photoError.visibility = View.VISIBLE
                ok = false
            }

            if (ok) {
                var next = Intent(this, TokenIssuedActivity::class.java)
                next.putExtra("token", "043")
                next.putExtra("name", intent.getStringExtra("name"))
                next.putExtra("cnic", intent.getStringExtra("cnic"))
                next.putExtra("members", intent.getIntExtra("members", 1))
                next.putExtra("area", area.text.toString().trim())
                next.putExtra("urgency", urgency)
                startActivity(next)

                setResult(RESULT_OK)
                finish()
            }
        }

        close.setOnClickListener {
            var closeIntent = Intent()
            closeIntent.putExtra("closed", true)
            setResult(RESULT_CANCELED, closeIntent)
            finish()
        }
    }
}
