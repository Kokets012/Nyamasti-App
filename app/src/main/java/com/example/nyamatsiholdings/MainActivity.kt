package com.nyamatsi.holdings

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.nyamatsiholdings.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup button click listeners
        findViewById<Button>(R.id.btnBookService).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewServices).setOnClickListener {
            startActivity(Intent(this, ServicesActivity::class.java))
        }

        findViewById<Button>(R.id.btnContact).setOnClickListener {
            startActivity(Intent(this, ContactActivity::class.java))
        }

        findViewById<Button>(R.id.btnAdmin).setOnClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
        }
    }
}