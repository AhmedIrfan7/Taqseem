package com.fast.taqseem

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DuplicateActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_duplicate)

        var back = findViewById<ImageView>(R.id.back)
        var moreBtn = findViewById<ImageView>(R.id.moreBtn)
        var mergeBtn = findViewById<TextView>(R.id.mergeBtn)
        var notSameBtn = findViewById<TextView>(R.id.notSameBtn)

        mergeBtn.setOnClickListener {
            Toast.makeText(this, getString(R.string.merged_toast), Toast.LENGTH_SHORT).show()
            finish()
        }

        notSameBtn.setOnClickListener {
            Toast.makeText(this, getString(R.string.kept_toast), Toast.LENGTH_SHORT).show()
            finish()
        }

        moreBtn.setOnClickListener {
            var intent = Intent(this, FamilyDetailActivity::class.java)
            intent.putExtra("token", "041")
            startActivity(intent)
        }

        back.setOnClickListener {
            finish()
        }
    }
}
