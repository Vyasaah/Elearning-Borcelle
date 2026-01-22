package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.editTextEmail)
        val etPassword = findViewById<EditText>(R.id.editTextPassword)
        val btnLogin = findViewById<Button>(R.id.buttonLogin)
        val tvRegister = findViewById<TextView>(R.id.textRegister)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            val savedEmail = sharedPref.getString("EMAIL", null)
            val savedPassword = sharedPref.getString("PASSWORD", null)
            // Default role STUDENT jika akun lama belum punya role
            val savedRole = sharedPref.getString("ROLE", "STUDENT")

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email and password are required", Toast.LENGTH_SHORT).show()
            } else if (email == savedEmail && password == savedPassword) {
                Toast.makeText(this, "Login successful as $savedRole", Toast.LENGTH_SHORT).show()

                if (savedRole == "TEACHER") {
                    val intent = Intent(this, DashboardGuruActivity::class.java)
                    startActivity(intent)
                } else {
                    val intent = Intent(this, DashboardStudentActivity::class.java)
                    startActivity(intent)
                }
                finish()

            } else {
                // Login Gagal
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}