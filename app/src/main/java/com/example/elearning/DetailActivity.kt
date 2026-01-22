package com.example.elearning

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        // Mengatur padding untuk system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnShare = findViewById<MaterialButton>(R.id.btnShare)
        val tvCourseName = findViewById<TextView>(R.id.tvCourseName)
        val tvDesc = findViewById<TextView>(R.id.tvDesc)

        // 2. Ambil Data Nama Kelas dari Intent
        val courseName = intent.getStringExtra("COURSE_NAME") ?: "Borcelle Class"
        tvCourseName.text = courseName

        // 3. Logika Tombol Back
        btnBack.setOnClickListener {
            finish()
        }

        // 4. Logika Tombol Share
        btnShare.setOnClickListener {
            val description = tvDesc.text.toString()

            // Teks yang akan dibagikan
            val shareText = """
                📚 *Info Kelas Baru di Borcelle E-Learning*
                
                Kelas: $courseName
                Instruktur: Mr. Borcelle Expert
                Jadwal: Mon & Thu, 09:00 - 11:00
                
                Deskripsi:
                $description
                
                Ayo belajar bareng! 🚀
            """.trimIndent()

            // Membuat Intent Implisit
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, shareText)
                type = "text/plain"
            }

            // Membuka menu pilihan aplikasi
            try {
                startActivity(Intent.createChooser(shareIntent, "Bagikan info kelas ke..."))
            } catch (e: Exception) {
                Toast.makeText(this, "Tidak ada aplikasi yang mendukung fitur ini", Toast.LENGTH_SHORT).show()
            }
        }
    }
}