package com.example.dccomics12302090

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dccomics12302090.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val duracaoMaterials = mapOf(
        "Aço Reforçado WayneTech" to 120,
        "Ligas Metálicas Kryptonianas" to 60,
        "Nanotecnologia Amazônica" to 30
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

        val materials= duracaoMaterials.keys.toList()

        val adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, materials
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spnChoice.adapter = adapter

        dc()
    }

    fun dc() {
        binding.btnCalculate.setOnClickListener {
            val selectedMaterialName =binding.spnChoice.selectedItem as String
            val materialValue =duracaoMaterials[selectedMaterialName] ?: 0

            if (selectedMaterialName == "Aço Reforçado WayneTech") {
                binding.tvResult.text = "Gastará cerca de 120 horas para concluir a construção."
            } else if (selectedMaterialName == "Ligas Metálicas Kryptonianas"){
                binding.tvResult.text = "Demorará 60 horas para concluir a construção."
            } else {
                binding.tvResult.text = " Levará apenas 30 horas para concluir a construção."
            }
        }
    }
}