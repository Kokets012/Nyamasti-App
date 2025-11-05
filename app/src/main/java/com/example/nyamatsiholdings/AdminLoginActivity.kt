package com.nyamatsi.holdings

//import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import com.example.nyamatsiholdings.R

class AdminLoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_login)

        initializeViews()
        setupLoginButton()
    }

    private fun initializeViews() {
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        progressBar = findViewById(R.id.progressBar)
    }

    private fun setupLoginButton() {
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simple hardcoded login for demo
            if (email == "admin@nyamatsi.com" && password == "admin123") {
                performLogin()
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun performLogin() {
        progressBar.visibility = View.VISIBLE
        btnLogin.isEnabled = false

        // Simulate login process
        Handler().postDelayed({
            progressBar.visibility = View.GONE
            btnLogin.isEnabled = true

            // For now, just show success and go back
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

            // In real app, you would start AdminDashboardActivity here
            // val intent = Intent(this, AdminDashboardActivity::class.java)
            // startActivity(intent)

            finish() // Go back to main screen for now
        }, 1500)
    }
}