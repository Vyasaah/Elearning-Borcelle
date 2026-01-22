package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import kotlin.jvm.java

class DashboardGuruActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard_guru)

        val cardCreateClass = findViewById<CardView>(R.id.cardCreateClass)
        val cardUploadMaterial = findViewById<CardView>(R.id.cardUploadMaterial)
        val cardCreateTask = findViewById<CardView>(R.id.cardAddAssignment)
        val cardSubmissions = findViewById<CardView>(R.id.cardSubmissions)
        val cardProfile = findViewById<CardView>(R.id.cardProfile)
        val cardLogout = findViewById<CardView>(R.id.cardLogout)

        cardCreateClass.setOnClickListener {
            val intent = Intent(this, CreateClassActivity::class.java)
            startActivity(intent)
        }

        cardUploadMaterial.setOnClickListener {
            val intent = Intent(this, UploadMaterialActivity::class.java)
            startActivity(intent)
        }

        cardCreateTask.setOnClickListener {
            val intent = Intent(this, Add_Assignment::class.java)
            startActivity(intent)
        }

        cardSubmissions.setOnClickListener {
            val intent = Intent(this, AssignmentAdmin::class.java)
            startActivity(intent)
        }

        cardProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        cardLogout.setOnClickListener {
            val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
            sharedPref.edit().clear().apply()

            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
