package com.example.elearning

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import kotlin.random.Random

class CreateClassActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_class)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val etClassName = findViewById<EditText>(R.id.etClassName)
        val btnCreate = findViewById<MaterialButton>(R.id.btnCreateClass)

        btnBack.setOnClickListener { finish() }

        btnCreate.setOnClickListener {
            val className = etClassName.text.toString()
            if (className.isNotEmpty()) {
                val classCode = generateClassCode()
                showSuccessDialog(classCode)
            } else {
                Toast.makeText(this, "Class Name is required!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateClassCode(): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
        return (1..6)
            .map { chars.random() }
            .joinToString("")
    }

    private fun showSuccessDialog(code: String) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Class Created!")
        builder.setMessage("Your Class Code is: $code\nShare this code with your students.")
        builder.setPositiveButton("Copy Code & Finish") { _, _ ->
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Class Code", code)
            clipboard.setPrimaryClip(clip)

            Toast.makeText(this, "Code Copied!", Toast.LENGTH_SHORT).show()
            finish()
        }
        builder.setCancelable(false)
        builder.show()
    }
}