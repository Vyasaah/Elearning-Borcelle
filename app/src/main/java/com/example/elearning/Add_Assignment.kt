package com.example.elearning

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import java.util.Calendar

class Add_Assignment : AppCompatActivity() {

    private val PICK_FILE_REQUEST = 202
    private lateinit var tvAttachmentName: TextView
    private lateinit var tvDateResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_assignment)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnClose = findViewById<ImageView>(R.id.btnClose)
        val btnAssign = findViewById<MaterialButton>(R.id.btnAssign)
        val btnAddAttachment = findViewById<MaterialButton>(R.id.btnAddAttachment)
        val btnSetDueDate = findViewById<LinearLayout>(R.id.btnSetDueDate)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDesc = findViewById<EditText>(R.id.etDescription)

        tvDateResult = findViewById(R.id.tvDateResult)
        tvAttachmentName = findViewById(R.id.tvAttachmentName)

        btnClose.setOnClickListener { finish() }

        btnSetDueDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    tvDateResult.text = formattedDate
                    tvDateResult.setTextColor(resources.getColor(R.color.borcelle_text))
                },
                year, month, day
            )
            datePickerDialog.show()
        }

        btnAddAttachment.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "*/*"
            startActivityForResult(Intent.createChooser(intent, "Select Attachment"), PICK_FILE_REQUEST)
        }

        btnAssign.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter assignment title!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Assignment Created Successfully!", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_FILE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            val fileUri: Uri? = data.data
            val path = fileUri?.path ?: "File"
            val simpleName = path.substringAfterLast("/")

            tvAttachmentName.text = "Attached: $simpleName"
            tvAttachmentName.visibility = View.VISIBLE
            Toast.makeText(this, "File attached!", Toast.LENGTH_SHORT).show()
        }
    }
}