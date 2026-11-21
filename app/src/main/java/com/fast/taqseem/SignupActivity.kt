package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        var back = findViewById<ImageView>(R.id.back)
        var volunteerCard = findViewById<RelativeLayout>(R.id.volunteerCard)
        var volunteerIcon = findViewById<ImageView>(R.id.volunteerIcon)
        var volunteerRadio = findViewById<ImageView>(R.id.volunteerRadio)
        var coordinatorCard = findViewById<RelativeLayout>(R.id.coordinatorCard)
        var coordinatorIcon = findViewById<ImageView>(R.id.coordinatorIcon)
        var coordinatorRadio = findViewById<ImageView>(R.id.coordinatorRadio)
        var name = findViewById<EditText>(R.id.name)
        var email = findViewById<EditText>(R.id.email)
        var emailCheck = findViewById<ImageView>(R.id.emailCheck)
        var password = findViewById<EditText>(R.id.password)
        var passwordBox = findViewById<LinearLayout>(R.id.passwordBox)
        var eye = findViewById<ImageView>(R.id.eye)
        var nameError = findViewById<TextView>(R.id.nameError)
        var emailError = findViewById<TextView>(R.id.emailError)
        var passwordError = findViewById<TextView>(R.id.passwordError)
        var createBtn = findViewById<TextView>(R.id.createBtn)
        var loginLink = findViewById<TextView>(R.id.loginLink)

        var role = "volunteer"

        volunteerCard.setOnClickListener {
            role = "volunteer"
            volunteerCard.setBackgroundResource(R.drawable.bg_card_selected)
            volunteerRadio.setImageResource(R.drawable.ic_radio_on)
            volunteerIcon.backgroundTintList = getColorStateList(R.color.green)
            volunteerIcon.imageTintList = getColorStateList(R.color.white)
            coordinatorCard.setBackgroundResource(R.drawable.bg_card)
            coordinatorRadio.setImageResource(R.drawable.ic_radio_off)
            coordinatorIcon.backgroundTintList = getColorStateList(R.color.green_soft)
            coordinatorIcon.imageTintList = getColorStateList(R.color.green)
        }

        coordinatorCard.setOnClickListener {
            role = "coordinator"
            coordinatorCard.setBackgroundResource(R.drawable.bg_card_selected)
            coordinatorRadio.setImageResource(R.drawable.ic_radio_on)
            coordinatorIcon.backgroundTintList = getColorStateList(R.color.green)
            coordinatorIcon.imageTintList = getColorStateList(R.color.white)
            volunteerCard.setBackgroundResource(R.drawable.bg_card)
            volunteerRadio.setImageResource(R.drawable.ic_radio_off)
            volunteerIcon.backgroundTintList = getColorStateList(R.color.green_soft)
            volunteerIcon.imageTintList = getColorStateList(R.color.green)
        }

        email.doAfterTextChanged {
            var text = email.text.toString().trim()
            if (text.contains("@") && text.contains(".")) {
                emailCheck.visibility = View.VISIBLE
                emailError.visibility = View.GONE
            } else {
                emailCheck.visibility = View.GONE
            }
        }

        password.doAfterTextChanged {
            var length = password.text.length
            if (length > 0 && length < 8) {
                passwordError.visibility = View.VISIBLE
                passwordBox.setBackgroundResource(R.drawable.bg_input_error)
            } else {
                passwordError.visibility = View.GONE
                passwordBox.setBackgroundResource(R.drawable.bg_input)
            }
        }

        var showPassword = false
        eye.setOnClickListener {
            if (showPassword) {
                password.transformationMethod = PasswordTransformationMethod.getInstance()
                eye.setImageResource(R.drawable.ic_eye_off)
                showPassword = false
            } else {
                password.transformationMethod = null
                eye.setImageResource(R.drawable.ic_eye)
                showPassword = true
            }
            password.setSelection(password.text.length)
        }

        createBtn.setOnClickListener {
            var nameText = name.text.toString().trim()
            var emailText = email.text.toString().trim()
            var passwordText = password.text.toString()
            var ok = true

            if (nameText.isEmpty()) {
                nameError.visibility = View.VISIBLE
                ok = false
            } else {
                nameError.visibility = View.GONE
            }

            if (!emailText.contains("@") || !emailText.contains(".")) {
                emailError.visibility = View.VISIBLE
                ok = false
            } else {
                emailError.visibility = View.GONE
            }

            if (passwordText.length < 8) {
                passwordError.visibility = View.VISIBLE
                passwordBox.setBackgroundResource(R.drawable.bg_input_error)
                ok = false
            }

            if (ok) {
                var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
                var editor = prefs.edit()
                editor.putString("name", nameText)
                editor.putString("email", emailText)
                editor.putString("role", role)
                editor.putBoolean("driveJoined", false)
                editor.commit()

                if (role == "coordinator") {
                    editor.putBoolean("loggedIn", true)
                    editor.commit()

                    var intent = Intent(this, MyDrivesActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                } else {
                    var intent = Intent(this, JoinDriveActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }

        back.setOnClickListener {
            finish()
        }

        loginLink.setOnClickListener {
            finish()
        }
    }
}
