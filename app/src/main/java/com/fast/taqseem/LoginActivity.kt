package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        var prefs = getSharedPreferences("taqseem", MODE_PRIVATE)
        var lang = prefs.getString("lang", "en")

        var langEn = findViewById<TextView>(R.id.langEn)
        var langUr = findViewById<TextView>(R.id.langUr)
        var email = findViewById<EditText>(R.id.email)
        var password = findViewById<EditText>(R.id.password)
        var eye = findViewById<ImageView>(R.id.eye)
        var emailError = findViewById<TextView>(R.id.emailError)
        var passwordError = findViewById<TextView>(R.id.passwordError)
        var loginBtn = findViewById<TextView>(R.id.loginBtn)
        var forgotPassword = findViewById<TextView>(R.id.forgotPassword)
        var createAccount = findViewById<TextView>(R.id.createAccount)

        if (lang == "ur") {
            langEn.setBackgroundResource(0)
            langEn.setTextColor(getColor(R.color.text_muted))
            langUr.setBackgroundResource(R.drawable.bg_pill)
            langUr.setTextColor(getColor(R.color.text_dark))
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

        loginBtn.setOnClickListener {
            var emailText = email.text.toString().trim()
            var passwordText = password.text.toString()
            var ok = true

            if (emailText.isEmpty() || !emailText.contains("@") || !emailText.contains(".")) {
                emailError.visibility = View.VISIBLE
                ok = false
            } else {
                emailError.visibility = View.GONE
            }

            if (passwordText.isEmpty()) {
                passwordError.visibility = View.VISIBLE
                ok = false
            } else {
                passwordError.visibility = View.GONE
            }

            if (ok) {
                var editor = prefs.edit()
                editor.putString("email", emailText)
                editor.commit()

                var role = prefs.getString("role", "volunteer")
                var driveJoined = prefs.getBoolean("driveJoined", false)
                if (role == "volunteer" && !driveJoined) {
                    var intent = Intent(this, JoinDriveActivity::class.java)
                    startActivity(intent)
                } else {
                    editor.putBoolean("loggedIn", true)
                    editor.commit()

                    var intent = Intent(this, VolunteerHomeActivity::class.java)
                    if (role == "coordinator") {
                        intent = Intent(this, MyDrivesActivity::class.java)
                    }
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
            }
        }

        forgotPassword.setOnClickListener {
            var intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }

        createAccount.setOnClickListener {
            var intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }
    }
}
