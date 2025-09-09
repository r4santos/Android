package com.example.locadoraveiculos12302090

import VeiculoModel
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.locadoraveiculos12302090.repository.AppDataBase

class MainActivity : AppCompatActivity() {

    private lateinit var edtMarca: EditText
    private lateinit var edtModelo: EditText
    private lateinit var edtAno: EditText
    private lateinit var edtPlaca: EditText
    private lateinit var edtCor: EditText
    private lateinit var edtTipo: EditText
    private lateinit var edtKM: EditText
    private lateinit var edtCombustivel: EditText
    private lateinit var edtDisponivel: EditText
    private lateinit var btnCadastrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtMarca = findViewById(R.id.edtMarca)
        edtModelo = findViewById(R.id.edtModelo)
        edtAno = findViewById(R.id.edtAno)
        edtPlaca = findViewById(R.id.edtPlaca)
        edtCor = findViewById(R.id.edtCor)
        edtTipo = findViewById(R.id.edtTipo)
        edtKM = findViewById(R.id.edtKilometragem)
        edtCombustivel = findViewById(R.id.edtCombustivel)
        edtDisponivel = findViewById(R.id.edtDisponivel)
        btnCadastrar = findViewById(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            CadastrarVeiculo()
        }
    }

    private fun CadastrarVeiculo() {
        val marca = edtMarca.text.toString().trim()
        val modelo = edtModelo.text.toString().trim()
        val ano = edtAno.text.toString().trim()
        val placa = edtPlaca.text.toString().trim()
        val cor = edtCor.text.toString().trim()
        val tipo = edtTipo.text.toString().trim()
        val km = edtKM.text.toString().trim()
        val combustivel = edtCombustivel.text.toString().trim()
        val disponivel = edtDisponivel.text.toString().trim()

        if(marca.isEmpty()){
            edtMarca.error = "Campo obrigatório"
            return
        }

        if(modelo.isEmpty()){
            edtModelo.error = "Campo obrigatório"
            return
        }

        if(ano.isEmpty()){
            edtAno.error = "Campo obrigatório"
            return
        }

        if(placa.isEmpty()){
            edtPlaca.error = "Campo obrigatório"
            return
        }

        if(cor.isEmpty()){
            edtCor.error = "Campo obrigatório"
            return
        }

        if(tipo.isEmpty()){
            edtTipo.error = "Campo obrigatório"
            return
        }

        if(km.isEmpty()){
            edtKM.error = "Campo obrigatório"
            return
        }

        if(combustivel.isEmpty()){
            edtCombustivel.error = "Campo obrigatório"
            return
        }

        if(disponivel.isEmpty()){
            edtDisponivel.error = "Campo obrigatório"
            return
        }

        val VeiculoDataBase = AppDataBase.getDataBase(this).VeiculoDAO()
        val RetornoIsert = VeiculoDataBase.insertUser(VeiculoModel().apply {
            this.marca = marca
            this.modelo = modelo
            this.ano = ano
            this.placa = placa
            this.cor = cor
            this.tipo = tipo
            this.kilometros = km
            this.combustivel = combustivel
            this.disponivel = disponivel
            this.proprietario
        })

        val intent = Intent(this, DetalhesActivity::class.java).apply {
            putExtra("marca", marca)
            putExtra("modelo", modelo)
            putExtra("ano", ano)
            putExtra("placa", placa)
            putExtra("cor", cor)
            putExtra("tipo", tipo)
            putExtra("kilometros", km)
            putExtra("combustivel", combustivel)
            putExtra("marca", disponivel)
        }

        startActivity(intent)
        Toast.makeText(this, "Veículo cadastrado com sucesso!", Toast.LENGTH_LONG).show()

        LimparCampos()
    }

    private fun LimparCampos() {
        edtMarca.text.clear()
        edtModelo.text.clear()
        edtAno.text.clear()
        edtPlaca.text.clear()
        edtCor.text.clear()
        edtTipo.text.clear()
        edtKM.text.clear()
        edtCombustivel.text.clear()
        edtDisponivel.text.clear()
    }
}