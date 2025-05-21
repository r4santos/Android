package com.example.calculosalariomensal12302090

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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

        val x = findViewById<EditText>(R.id.edtGanhoHora)
        val y = findViewById<EditText>(R.id.edtHorasTrabalhadas)
        val calcular = findViewById<Button>(R.id.btnEnviar)
        val resultado = findViewById<TextView>(R.id.tvResultado)

        calcular.setOnClickListener(){
            val ganhoHora = x.text.toString().toDoubleOrNull()
            val horaTrabalhada = y.text.toString().toDoubleOrNull()

            if (ganhoHora != null && horaTrabalhada != null){
                val salario = horaTrabalhada * ganhoHora

                resultado.text = "Seu salário neste mês é: R$${"%.2f".format(salario)}"
            } else {
                resultado.text = "Insira valores válidos!"
            }
        }
    }
}