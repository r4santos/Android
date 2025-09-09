package com.example.locadoraveiculos12302090

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.locadoraveiculos12302090.repository.AppDataBase

class DetalhesActivity : AppCompatActivity() {

    private lateinit var tvMarca: TextView
    private lateinit var tvModelo: TextView
    private lateinit var tvAno: TextView
    private lateinit var tvPlaca: TextView
    private lateinit var tvCor: TextView
    private lateinit var tvTipo: TextView
    private lateinit var tvKM: TextView
    private lateinit var tvCombustivel: TextView
    private lateinit var tvDisponivel: TextView
    private lateinit var tvProprietario: TextView
    private lateinit var btnVoltar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvMarca = findViewById(R.id.tvMarca)
        tvModelo = findViewById(R.id.tvModelo)
        tvAno = findViewById(R.id.tvAno)
        tvPlaca = findViewById(R.id.tvPlaca)
        tvCor = findViewById(R.id.tvCor)
        tvTipo = findViewById(R.id.tvTipo)
        tvKM = findViewById(R.id.tvKM)
        tvCombustivel = findViewById(R.id.tvCombustivel)
        tvDisponivel = findViewById(R.id.tvDisponivel)
        tvProprietario = findViewById(R.id.tvProprietario)
        btnVoltar = findViewById(R.id.btnVoltar)

        val VeiculoDatabase = AppDataBase.getDataBase(this).VeiculoDAO()
        val retunSelect = VeiculoDatabase.get(1)

        retunSelect.let {
            tvMarca.text = "Marca: ${it.marca}"
            tvModelo.text = "Modelo: ${it.modelo}"
            tvAno.text = "Ano: ${it.ano}"
            tvPlaca.text = "Placa: ${it.placa}"
            tvCor.text = "Cor: ${it.cor}"
            tvTipo.text = "Tipo: ${it.tipo}"
            tvKM.text = "Kilometragem: ${it.kilometros}"
            tvCombustivel.text = "Combustível: ${it.combustivel}"
            tvDisponivel.text = "Disponível: ${it.disponivel}"
            tvProprietario.text = "Proprietário: ${it.proprietario}"
        }

        btnVoltar.setOnClickListener {
            onBackPressed()
        }
    }
}