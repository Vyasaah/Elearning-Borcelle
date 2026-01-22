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

class JoinClassActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_join_class)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val etClassCode = findViewById<EditText>(R.id.etClassCode)
        val btnJoin = findViewById<MaterialButton>(R.id.btnJoin)
        val tvHelp = findViewById<TextView>(R.id.tvHelp)

        // 2. Logika Tombol Back
        btnBack.setOnClickListener {
            finish()
        }

        // 3. Logika Tombol Join
        btnJoin.setOnClickListener {
            val code = etClassCode.text.toString().trim()

            if (code.isEmpty()) {
                Toast.makeText(this, "Please enter the class code", Toast.LENGTH_SHORT).show()
            } else if (code.length < 5) {
                Toast.makeText(this, "Invalid class code format", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Successfully joined class: $code", Toast.LENGTH_LONG).show()
                finish()
            }
        }

        // 4. Logika Tombol Help
        tvHelp.setOnClickListener {
            Toast.makeText(this, "Ask your teacher for the 6-digit code", Toast.LENGTH_LONG).show()
        }
    }
}