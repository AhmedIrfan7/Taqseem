package com.fast.taqseem

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged

class AnnouncementActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_announcement)

        var close = findViewById<ImageView>(R.id.close)
        var recipients = findViewById<LinearLayout>(R.id.recipients)
        var recipientsText = findViewById<TextView>(R.id.recipientsText)
        var message = findViewById<EditText>(R.id.message)
        var charCount = findViewById<TextView>(R.id.charCount)
        var messageError = findViewById<TextView>(R.id.messageError)
        var previewText = findViewById<TextView>(R.id.previewText)
        var sendBtn = findViewById<LinearLayout>(R.id.sendBtn)
        var sendText = findViewById<TextView>(R.id.sendText)

        var quick = arrayOf(
            findViewById<TextView>(R.id.quick1),
            findViewById<TextView>(R.id.quick2),
            findViewById<TextView>(R.id.quick3),
            findViewById<TextView>(R.id.quick4)
        )
        var quickTexts = arrayOf(
            getString(R.string.quick1_text),
            getString(R.string.quick2_text),
            getString(R.string.quick3_text),
            getString(R.string.quick4_text)
        )

        charCount.text = getString(R.string.char_count, 0)

        message.doAfterTextChanged {
            var text = message.text.toString()
            charCount.text = getString(R.string.char_count, text.length)
            if (text.trim().isEmpty()) {
                previewText.text = getString(R.string.message_hint)
            } else {
                previewText.text = text
                messageError.visibility = View.GONE
            }
        }

        for (i in 0..3) {
            quick[i].setOnClickListener {
                message.setText(quickTexts[i])
                message.setSelection(message.text.length)
            }
        }

        var toAll = true
        recipients.setOnClickListener {
            if (toAll) {
                recipientsText.text = getString(R.string.to_pending_volunteers)
                sendText.text = getString(R.string.send_to_2)
                toAll = false
            } else {
                recipientsText.text = getString(R.string.to_all_volunteers)
                sendText.text = getString(R.string.send_to_12)
                toAll = true
            }
        }

        sendBtn.setOnClickListener {
            if (message.text.toString().trim().isEmpty()) {
                messageError.visibility = View.VISIBLE
            } else {
                Toast.makeText(this, getString(R.string.sent_toast), Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        close.setOnClickListener {
            finish()
        }
    }
}
