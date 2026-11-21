package com.fast.taqseem

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        var back = findViewById<ImageView>(R.id.back)
        var email = findViewById<EditText>(R.id.email)
        var emailError = findViewById<TextView>(R.id.emailError)
        var sendBtn = findViewById<TextView>(R.id.sendBtn)
        var sentBox = findViewById<LinearLayout>(R.id.sentBox)
        var backToLogin = findViewById<TextView>(R.id.backToLogin)

        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        email.setText(prefs.getString("email", ""))

        sendBtn.setOnClickListener {
            var emailText = email.text.toString().trim()
            if (emailText.contains("@") && emailText.contains(".")) {
                emailError.visibility = View.GONE
                sentBox.visibility = View.VISIBLE
            } else {
                emailError.visibility = View.VISIBLE
                sentBox.visibility = View.GONE
            }
        }

        back.setOnClickListener {
            finish()
        }

        backToLogin.setOnClickListener {
            finish()
        }
    }
}
