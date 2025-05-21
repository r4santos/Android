package com.example.calculonotas12302090

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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

        val x = findViewById<EditText>(R.id.edtNota1)
        val y = findViewById<EditText>(R.id.edtNota2)
        val resultado = findViewById<TextView>(R.id.tvResultado)
        val calcular = findViewById<Button>(R.id.btnCalcular)

        calcular.setOnClickListener() {
            val nota1 = x.text.toString().toIntOrNull()
            val nota2 = y.text.toString().toIntOrNull()

            if (nota1 != null && nota2 != null){
                val media = (nota1 + nota2) / 2;

                if (media == 10) {
                    resultado.text = "Aprovado com Distinção"
                } else if (media >= 7) {
                    resultado.text = "Aprovado"
                } else {
                    resultado.text = "Reprovado"
                }
            } else {
                resultado.text = "Insira valores válidos"
            }
        }
    }
}