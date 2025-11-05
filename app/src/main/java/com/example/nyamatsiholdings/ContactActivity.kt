package com.nyamatsi.holdings

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.example.nyamatsiholdings.R

class ContactActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        findViewById<Button>(R.id.btnCall).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+27790927401")
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnEmail).setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:nyamatsiholdings@gmail.com")
                putExtra(Intent.EXTRA_SUBJECT, "Inquiry - Nyamatsi Holdings")
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnWhatsApp).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://wa.me/27790927401")
            }
            startActivity(intent)
        }
    }
}