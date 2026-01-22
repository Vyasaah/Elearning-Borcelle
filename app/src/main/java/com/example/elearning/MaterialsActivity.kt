package com.example.elearning

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

// Ubah nama class jadi MaterialsActivity agar sesuai konvensi
class MaterialsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_materials)

        // 1. Inisialisasi Tombol Back
        val btnBack = findViewById<ImageView>(R.id.btn_back_materials)

        // 2. Logika Tombol Back
        btnBack.setOnClickListener {
            finish()
        }

        // 3. Membuat Item Materi bisa diklik
        val cardMatematika = findViewById<CardView>(R.id.card_matematika)
        val cardFisika = findViewById<CardView>(R.id.card_fisika)
        val cardKimia = findViewById<CardView>(R.id.card_kimia)

        cardMatematika.setOnClickListener {
            Toast.makeText(this, "Membuka Materi Matematika...", Toast.LENGTH_SHORT).show()
        }

        cardFisika.setOnClickListener {
            Toast.makeText(this, "Membuka Materi Fisika...", Toast.LENGTH_SHORT).show()
        }

        cardKimia.setOnClickListener {
            Toast.makeText(this, "Membuka Materi Kimia...", Toast.LENGTH_SHORT).show()
        }
    }
}