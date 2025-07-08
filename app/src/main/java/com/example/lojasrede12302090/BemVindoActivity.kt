package com.example.lojasrede12302090

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BemVindoActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var btBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bem_vindo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvWelcome = findViewById(R.id.tvWelcome)
        btBack = findViewById(R.id.btnBack)

        btBack.setOnClickListener {
            finish()
        }

        val userName = intent.getStringExtra("USER_NAME") ?: "Guest"

        tvWelcome.text = "Welcome, $userName"
    }
}
