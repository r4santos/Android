package com.example.consumerbank12302090

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val codeEditText = findViewById<EditText>(R.id.codeEditText)
        val searchButton = findViewById<Button>(R.id.searchButton)

        searchButton.setOnClickListener {
            val code = codeEditText.text.toString().trim()

            if (code.isNotEmpty()) {
                val intent = Intent(this, ResultActivity::class.java)

                intent.putExtra("CODE_EXTRA", code)

                startActivity(intent)
            } else {
                Toast.makeText(this, "Please, enter a code.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}