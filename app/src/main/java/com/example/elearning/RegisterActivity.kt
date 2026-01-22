package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // === Inisialisasi View ===
        val etName = findViewById<EditText>(R.id.etName)
        val etIdNumber = findViewById<EditText>(R.id.etIdNumber)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvLogin = findViewById<TextView>(R.id.tvLogin)

        // Radio Button untuk Role
        val rbTeacher = findViewById<RadioButton>(R.id.rbTeacher)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        // === Klik Register ===
        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val idNumber = etIdNumber.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            val role = if (rbTeacher.isChecked) "TEACHER" else "STUDENT"

            when {
                name.isEmpty() || idNumber.isEmpty() || email.isEmpty() || password.isEmpty() ->
                    Toast.makeText(this, "Semua data wajib diisi", Toast.LENGTH_SHORT).show()

                password != confirmPassword ->
                    Toast.makeText(this, "Password tidak sama", Toast.LENGTH_SHORT).show()

                else -> {
                    // Simpan data ke SharedPreferences
                    sharedPref.edit().apply {
                        putString("NAME", name)
                        putString("ID_NUMBER", idNumber)
                        putString("EMAIL", email)
                        putString("PASSWORD", password)
                        putString("ROLE", role)
                        apply()
                    }

                    Toast.makeText(this, "Register berhasil sebagai $role", Toast.LENGTH_SHORT).show()

                    // Pindah ke Login
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }
        }

        // === Klik Text Login ===
        tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}