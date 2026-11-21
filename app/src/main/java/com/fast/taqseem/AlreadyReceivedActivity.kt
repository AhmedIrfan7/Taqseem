package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AlreadyReceivedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_already_received)

        var dim = findViewById<View>(R.id.dim)
        var body = findViewById<TextView>(R.id.body)
        var recordTitle = findViewById<TextView>(R.id.recordTitle)
        var recordWhen = findViewById<TextView>(R.id.recordWhen)
        var reasonBox = findViewById<LinearLayout>(R.id.reasonBox)
        var reason = findViewById<EditText>(R.id.reason)
        var reasonError = findViewById<TextView>(R.id.reasonError)
        var giveAnywayBtn = findViewById<TextView>(R.id.giveAnywayBtn)
        var dontGiveBtn = findViewById<TextView>(R.id.dontGiveBtn)
        var giveAnywayLink = findViewById<TextView>(R.id.giveAnywayLink)

        var item = intent.getStringExtra("item")
        var token = intent.getStringExtra("token")
        var name = intent.getStringExtra("name")

        var itemName = getString(R.string.ration_bag)
        var whenText = getString(R.string.ration_when)
        var record = getString(R.string.ration_record)
        var by = getString(R.string.name_bilal)
        if (item == "medicine") {
            itemName = getString(R.string.medicine_kit)
            whenText = getString(R.string.medicine_when)
            record = getString(R.string.medicine_record)
            by = getString(R.string.name_hamza)
        }

        body.text = getString(R.string.received_body, name, token, itemName, whenText, by)
        recordTitle.text = getString(R.string.item_times, itemName, 1)
        recordWhen.text = record

        dontGiveBtn.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }

        giveAnywayLink.setOnClickListener {
            reasonBox.visibility = View.VISIBLE
            giveAnywayLink.visibility = View.GONE
            reason.requestFocus()
        }

        giveAnywayBtn.setOnClickListener {
            var text = reason.text.toString().trim()
            if (text.isEmpty()) {
                reasonError.visibility = View.VISIBLE
            } else {
                var intent = Intent()
                intent.putExtra("item", item)
                intent.putExtra("reason", text)
                setResult(RESULT_OK, intent)
                finish()
            }
        }

        dim.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}
