package com.example.cadastrocartoes

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadastrocartoes.Repository.AppDataBase

class DatailsActivity : AppCompatActivity() {

    private lateinit var tvCardNumber: TextView
    private lateinit var tvHolder: TextView
    private lateinit var tvExpiry: TextView
    private lateinit var tvCvv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_datails)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvCardNumber = findViewById(R.id.tvCardNumber)
        tvHolder = findViewById(R.id.tvCardHolder)
        tvExpiry = findViewById(R.id.tvExpiry)
        tvCvv = findViewById(R.id.tvCvv)

        val cardDataBase = AppDataBase.getDataBase(this).CardDao()
        val returnSelect = cardDataBase.get(1)

        returnSelect.let {
            tvCardNumber.text = "Número: ${it.number_card}"
            tvHolder.text = "Titular: ${it.holder}"
            tvExpiry.text = "Expiration date: ${it.expiration_date}"
            tvCvv.text = "CVV: ${it.cvv}"
        }
    }
}