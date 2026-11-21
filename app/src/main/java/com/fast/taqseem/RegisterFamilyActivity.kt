package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged

class RegisterFamilyActivity : AppCompatActivity() {

    var all = ArrayList<Family>()
    var members = 1
    var cnicValid = false

    var launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            finish()
        } else if (it.data?.getBooleanExtra("closed", false) == true) {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_family)

        var close = findViewById<ImageView>(R.id.close)
        var headName = findViewById<EditText>(R.id.headName)
        var cnic = findViewById<EditText>(R.id.cnic)
        var phone = findViewById<EditText>(R.id.phone)
        var cnicCheck = findViewById<ImageView>(R.id.cnicCheck)
        var cnicOk = findViewById<TextView>(R.id.cnicOk)
        var cnicError = findViewById<TextView>(R.id.cnicError)
        var nameError = findViewById<TextView>(R.id.nameError)
        var membersMinus = findViewById<ImageView>(R.id.membersMinus)
        var membersPlus = findViewById<ImageView>(R.id.membersPlus)
        var membersCount = findViewById<TextView>(R.id.membersCount)
        var nextBtn = findViewById<TextView>(R.id.nextBtn)

        all = getSampleFamilies()

        cnic.doAfterTextChanged {
            var digits = cnic.text.toString().replace("-", "")
            cnicValid = false
            cnicCheck.visibility = View.GONE
            cnicOk.visibility = View.GONE
            cnicError.visibility = View.GONE

            if (digits.length == 13) {
                var sameToken = ""
                for (family in all) {
                    if (family.cnic.replace("-", "") == digits) {
                        sameToken = family.token
                    }
                }

                if (sameToken.isEmpty()) {
                    cnicValid = true
                    cnicCheck.visibility = View.VISIBLE
                    cnicOk.visibility = View.VISIBLE
                } else {
                    cnicError.text = getString(R.string.cnic_duplicate, sameToken)
                    cnicError.visibility = View.VISIBLE
                }
            }
        }

        membersMinus.setOnClickListener {
            if (members > 1) {
                members = members - 1
                membersCount.text = members.toString()
            }
        }

        membersPlus.setOnClickListener {
            if (members < 30) {
                members = members + 1
                membersCount.text = members.toString()
            }
        }

        nextBtn.setOnClickListener {
            var name = headName.text.toString().trim()
            var digits = cnic.text.toString().replace("-", "")
            var ok = true

            if (name.isEmpty()) {
                nameError.visibility = View.VISIBLE
                ok = false
            } else {
                nameError.visibility = View.GONE
            }

            if (digits.length != 13) {
                cnicError.text = getString(R.string.error_cnic)
                cnicError.visibility = View.VISIBLE
                ok = false
            } else if (!cnicValid) {
                ok = false
            }

            if (ok) {
                var cnicText = digits.substring(0, 5) + "-" + digits.substring(5, 12) + "-" + digits.substring(12)
                var intent = Intent(this, RegisterNeedsActivity::class.java)
                intent.putExtra("name", name)
                intent.putExtra("cnic", cnicText)
                intent.putExtra("phone", phone.text.toString().trim())
                intent.putExtra("members", members)
                launcher.launch(intent)
            }
        }

        close.setOnClickListener {
            finish()
        }
    }
}
