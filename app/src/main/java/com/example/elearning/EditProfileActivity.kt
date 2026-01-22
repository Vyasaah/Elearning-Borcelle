package com.example.elearning

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        val etName = findViewById<EditText>(R.id.etEditName)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val etPhone = findViewById<EditText>(R.id.etEditPhone)
        val tvRole = findViewById<TextView>(R.id.tvRole)
        val btnSave = findViewById<MaterialButton>(R.id.btnSaveProfile)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // 2. Ambil Data dari SharedPreferences
        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val savedName = sharedPref.getString("NAME", "User")
        val savedEmail = sharedPref.getString("EMAIL", "email@example.com")
        val savedRole = sharedPref.getString("ROLE", "TEACHER")

        // 3. Tampilkan Data ke Layar
        etName.setText(savedName)
        etEmail.setText(savedEmail)
        tvRole.text = savedRole

        // 4. Tombol Back
        btnBack.setOnClickListener { finish() }

        // 5. Tombol Save
        btnSave.setOnClickListener {
            val newName = etName.text.toString()
            val newPhone = etPhone.text.toString()

            if (newName.isEmpty()) {
                Toast.makeText(this, "Name cannot be empty!", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan Nama Baru
                sharedPref.edit().apply {
                    putString("NAME", newName)
                    apply()
                }
                Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}