package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NewDriveItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_drive_items)

        var close = findViewById<ImageView>(R.id.close)
        var blanketItem = findViewById<LinearLayout>(R.id.blanketItem)
        var clothesItem = findViewById<LinearLayout>(R.id.clothesItem)
        var waterItem = findViewById<LinearLayout>(R.id.waterItem)
        var babyFoodItem = findViewById<LinearLayout>(R.id.babyFoodItem)
        var customItem = findViewById<LinearLayout>(R.id.customItem)
        var customItemName = findViewById<TextView>(R.id.customItemName)
        var quickBlanket = findViewById<TextView>(R.id.quickBlanket)
        var quickClothes = findViewById<TextView>(R.id.quickClothes)
        var quickWater = findViewById<TextView>(R.id.quickWater)
        var quickBabyFood = findViewById<TextView>(R.id.quickBabyFood)
        var addAnother = findViewById<LinearLayout>(R.id.addAnother)
        var addBox = findViewById<LinearLayout>(R.id.addBox)
        var newItemName = findViewById<EditText>(R.id.newItemName)
        var addItemBtn = findViewById<TextView>(R.id.addItemBtn)
        var createBtn = findViewById<TextView>(R.id.createBtn)

        var editButtons = arrayOf(
            findViewById<ImageView>(R.id.rationEdit),
            findViewById<ImageView>(R.id.tentEdit),
            findViewById<ImageView>(R.id.medicineEdit),
            findViewById<ImageView>(R.id.hygieneEdit)
        )
        var itemNames = arrayOf(
            getString(R.string.ration_bag),
            getString(R.string.tent),
            getString(R.string.medicine_kit),
            getString(R.string.hygiene_kit)
        )

        for (i in 0..3) {
            editButtons[i].setOnClickListener {
                Toast.makeText(this, getString(R.string.edit_item, itemNames[i]), Toast.LENGTH_SHORT).show()
            }
        }

        quickBlanket.setOnClickListener {
            blanketItem.visibility = View.VISIBLE
            quickBlanket.visibility = View.GONE
        }

        quickClothes.setOnClickListener {
            clothesItem.visibility = View.VISIBLE
            quickClothes.visibility = View.GONE
        }

        quickWater.setOnClickListener {
            waterItem.visibility = View.VISIBLE
            quickWater.visibility = View.GONE
        }

        quickBabyFood.setOnClickListener {
            babyFoodItem.visibility = View.VISIBLE
            quickBabyFood.visibility = View.GONE
        }

        addAnother.setOnClickListener {
            addBox.visibility = View.VISIBLE
            addAnother.visibility = View.GONE
            newItemName.requestFocus()
        }

        addItemBtn.setOnClickListener {
            var name = newItemName.text.toString().trim()
            if (name.isNotEmpty()) {
                customItemName.text = name
                customItem.visibility = View.VISIBLE
                addBox.visibility = View.GONE
            }
        }

        createBtn.setOnClickListener {
            var intent = Intent()
            setResult(RESULT_OK, intent)
            finish()
        }

        close.setOnClickListener {
            var intent = Intent()
            intent.putExtra("closed", true)
            setResult(RESULT_CANCELED, intent)
            finish()
        }
    }
}
