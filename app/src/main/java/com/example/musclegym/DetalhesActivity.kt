package com.example.musclegym

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.musclegym.Repository.AppDataBase

class DetalhesActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvDesc: TextView
    private lateinit var tvPrice: TextView
    private  lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvName = findViewById(R.id.tvName)
        tvDesc = findViewById(R.id.tvDesc)
        tvPrice = findViewById(R.id.tvPrice)
        btnBack = findViewById(R.id.btnBack)

        val supDataBase = AppDataBase.getDataBase(this).suplementoDAO()
        val retunSelect = supDataBase.get(1)

        retunSelect.let {
            tvName.text = "Nome: ${it.nome}"
            tvDesc.text = "Descrição: ${it.descricao}"
            tvPrice.text = "Preço: R$${it.preco}"
        }

        btnBack.setOnClickListener{
            onBackPressed()
        }
    }
}