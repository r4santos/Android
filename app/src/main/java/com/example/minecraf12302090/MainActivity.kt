package com.example.minecraf12302090

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.minecraf12302090.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val duracaoMaterials = mapOf(
        "Madeira" to 100,
        "Ouro" to 50,
        "Diamante" to 25
    )

    override fun onCreate(savedInstanceState: Bundle?) {

        binding = ActivityMainBinding.inflate(layoutInflater)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        val materials = duracaoMaterials.keys.toList()

        val adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, materials
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spnChoice.adapter = adapter

        minecraft()
    }

    fun minecraft() {
        binding.btnCalculate.setOnClickListener {
            val selectedMaterialName = binding.spnChoice.selectedItem as String
            val materialValue = duracaoMaterials[selectedMaterialName] ?: 0
            val constructors = binding.edtConstructors.text.toString().toDoubleOrNull() ?: 0.0

            if (constructors > 0) {
                val resultado = materialValue / constructors
                binding.tvResult.text = "Tempo Estimado de Construção: %.2f Horas".format(resultado)
            } else {
                binding.tvResult.text = "Número de construtores inválido"
            }

        }
    }
}