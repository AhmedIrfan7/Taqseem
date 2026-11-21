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

class JoinDriveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_join_drive)

        var back = findViewById<ImageView>(R.id.back)
        var codeError = findViewById<TextView>(R.id.codeError)
        var driveFound = findViewById<TextView>(R.id.driveFound)
        var driveCard = findViewById<LinearLayout>(R.id.driveCard)
        var joinBtn = findViewById<TextView>(R.id.joinBtn)

        var boxes = arrayOf(
            findViewById<EditText>(R.id.code1),
            findViewById<EditText>(R.id.code2),
            findViewById<EditText>(R.id.code3),
            findViewById<EditText>(R.id.code4),
            findViewById<EditText>(R.id.code5),
            findViewById<EditText>(R.id.code6)
        )

        for (i in 0..5) {
            boxes[i].doAfterTextChanged {
                if (boxes[i].text.length == 1 && i < 5) {
                    boxes[i + 1].requestFocus()
                }

                var code = ""
                for (box in boxes) {
                    code = code + box.text.toString()
                }

                if (code.length == 6) {
                    codeError.visibility = View.GONE
                    driveFound.visibility = View.VISIBLE
                    driveCard.visibility = View.VISIBLE
                } else {
                    driveFound.visibility = View.GONE
                    driveCard.visibility = View.GONE
                }
            }
        }

        joinBtn.setOnClickListener {
            var code = ""
            for (box in boxes) {
                code = code + box.text.toString()
            }

            if (code.length < 6) {
                codeError.visibility = View.VISIBLE
            } else {
                var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
                var editor = prefs.edit()
                editor.putBoolean("driveJoined", true)
                editor.putBoolean("loggedIn", true)
                editor.commit()

                var intent = Intent(this, VolunteerHomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        }

        back.setOnClickListener {
            finish()
        }
    }
}
