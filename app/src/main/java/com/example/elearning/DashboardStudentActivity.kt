package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DashboardStudentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard_student)

        val tvGreetingName = findViewById<TextView>(R.id.tvGreetingName)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)
        val btnCourseMath = findViewById<Button>(R.id.btnCourseMath)
        val btnCoursePMK = findViewById<Button>(R.id.btnCoursePMK)
        val btnJoinClass = findViewById<Button>(R.id.btnJoinClass)
        val btnCreateClass = findViewById<Button>(R.id.btnCreateClass)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val userName = sharedPref.getString("NAME", "Student")

        tvGreetingName.text = "Hi, $userName!"

        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnCourseMath.setOnClickListener {
            val intent = Intent(this, layout_dalam_kelas::class.java)
            intent.putExtra("COURSE_NAME", "Mathematics")
            startActivity(intent)
        }

        btnCoursePMK.setOnClickListener {
            val intent = Intent(this, layout_dalam_kelas::class.java)
            intent.putExtra("COURSE_NAME", "PMK-2026")
            startActivity(intent)
        }


        btnJoinClass.setOnClickListener {
            val intent = Intent(this, JoinClassActivity::class.java)
            startActivity(intent)
        }

        btnCreateClass.setOnClickListener {
            Toast.makeText(this, "Fitur Create Class ditekan", Toast.LENGTH_SHORT).show()
        }

        val btnProfile = findViewById<ImageView>(R.id.btnProfile)
        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        val btnNotification = findViewById<ImageView>(R.id.btnNotification)

        btnNotification.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
    }
}