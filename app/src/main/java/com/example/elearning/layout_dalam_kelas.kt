package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class layout_dalam_kelas : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_layout_dalam_kelas)

        // Mengatur padding agar tidak tertutup system bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        val tvCourseTitle = findViewById<TextView>(R.id.tvCourseTitle)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnInfoKelas = findViewById<ImageView>(R.id.btnInfoKelas) // Tombol Baru

        val btnAssignment = findViewById<Button>(R.id.btnAssignment)
        val btnMaterials = findViewById<Button>(R.id.btnMaterials)
        val btnComments = findViewById<Button>(R.id.btnComments)

        // 2. Ambil Data Nama Kelas dari Intent
        val courseName = intent.getStringExtra("COURSE_NAME")
        tvCourseTitle.text = courseName ?: "Course DetailActivity"

        // 3. Logika Tombol Back
        btnBack.setOnClickListener {
            finish()
        }

        // 4. Logika Tombol Info
        btnInfoKelas.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("COURSE_NAME", courseName)
            startActivity(intent)
        }

        // 5. Logika Tombol Assignment
        btnAssignment.setOnClickListener {
            val intent = Intent(this, Halaman_Assignment::class.java)
            intent.putExtra("COURSE_NAME", courseName)
            startActivity(intent)
        }

        // 6. Logika Tombol Materials
        btnMaterials.setOnClickListener {
            val intent = Intent(this, MaterialsActivity::class.java)
            intent.putExtra("COURSE_NAME", courseName)
            startActivity(intent)
        }

        // 7. Logika Tombol Comments
        btnComments.setOnClickListener {
            val intent = Intent(this, CommentsActivity::class.java)
            intent.putExtra("COURSE_NAME", courseName)
            startActivity(intent)
        }
    }
}