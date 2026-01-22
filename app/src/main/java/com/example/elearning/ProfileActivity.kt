package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvRole: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // === 1. Inisialisasi View ===
        val btnHome = findViewById<ImageView>(R.id.btn_nav_home)

        val btnNotif = findViewById<ImageView>(R.id.btnNotification)

        val btnEditProfile = findViewById<MaterialButton>(R.id.btn_edit_profile)
        val btnLogout = findViewById<MaterialButton>(R.id.btn_logout)

        tvName = findViewById(R.id.tv_name)
        tvEmail = findViewById(R.id.tv_email)
        tvRole = findViewById(R.id.tv_role)

        // === 2. Load Data ===
        loadUserData()

        // === 3. Logika Tombol Home ===
        btnHome.setOnClickListener {
            val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
            val role = sharedPref.getString("ROLE", "STUDENT")

            if (role == "TEACHER") {
                val intent = Intent(this, DashboardGuruActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                startActivity(intent)
            } else {
                val intent = Intent(this, DashboardStudentActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                startActivity(intent)
            }
            finish()
        }

        // === 4. Logika Tombol Edit Profile ===
        btnEditProfile.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        // === 5. Logika Tombol Logout ===
        btnLogout.setOnClickListener {
            val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
            sharedPref.edit().clear().apply()

            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // === 6. Logika Notifikasi ===
        btnNotif.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadUserData()
    }

    private fun loadUserData() {
        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val userName = sharedPref.getString("NAME", "User")
        val userEmail = sharedPref.getString("EMAIL", "email@example.com")
        val userRole = sharedPref.getString("ROLE", "STUDENT")

        tvName.text = userName
        tvEmail.text = userEmail
        tvRole.text = userRole
    }
}