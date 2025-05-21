package com.example.saudeja12302090

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.saudeja12302090.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    val medicament = mapOf(
        "DIPIRONA" to true,
        "CARVEROL" to true,
        "AMOXILINA" to true,
        "ALPRAZOLAM" to false,
        "NEOSORO" to false,
        "PARACETAMOL" to false,
        "IBUPROFENO" to true
    )

    override fun onCreate(savedInstanceState: Bundle?) {

        binding =ActivityMainBinding.inflate(layoutInflater)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnConsult.setOnClickListener {
            verify()
        }
    }
    fun verify() {
        val medicine = binding.edtMedicine.text.toString()
        val medicineU = binding.edtMedicine.text.toString().uppercase()
        val disponivel = medicament[medicine]

        if (medicament[medicineU] == true){
            binding.tvResult.text = "${medicine} está disponível em estoque."
        } else  {
            binding.tvResult.text = "${medicine} não está disponível em estoque."
        }
    }
}