package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class NewDriveActivity : AppCompatActivity() {

    var launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            var intent = Intent(this, DriveReadyActivity::class.java)
            startActivity(intent)
            finish()
        } else if (it.data?.getBooleanExtra("closed", false) == true) {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_drive)

        var close = findViewById<ImageView>(R.id.close)
        var driveName = findViewById<EditText>(R.id.driveName)
        var area = findViewById<EditText>(R.id.area)
        var starts = findViewById<EditText>(R.id.starts)
        var ends = findViewById<EditText>(R.id.ends)
        var nameError = findViewById<TextView>(R.id.nameError)
        var areaError = findViewById<TextView>(R.id.areaError)
        var datesError = findViewById<TextView>(R.id.datesError)
        var nextBtn = findViewById<TextView>(R.id.nextBtn)

        nextBtn.setOnClickListener {
            var ok = true

            if (driveName.text.toString().trim().isEmpty()) {
                nameError.visibility = View.VISIBLE
                ok = false
            } else {
                nameError.visibility = View.GONE
            }

            if (area.text.toString().trim().isEmpty()) {
                areaError.visibility = View.VISIBLE
                ok = false
            } else {
                areaError.visibility = View.GONE
            }

            if (starts.text.toString().trim().isEmpty() || ends.text.toString().trim().isEmpty()) {
                datesError.visibility = View.VISIBLE
                ok = false
            } else {
                datesError.visibility = View.GONE
            }

            if (ok) {
                var intent = Intent(this, NewDriveItemsActivity::class.java)
                intent.putExtra("driveName", driveName.text.toString().trim())
                launcher.launch(intent)
            }
        }

        close.setOnClickListener {
            finish()
        }
    }
}
