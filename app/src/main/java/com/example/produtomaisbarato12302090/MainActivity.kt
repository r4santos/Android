package com.example.produtomaisbarato12302090

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.produtomaisbarato12302090.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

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

        binding.btnVerify.setOnClickListener {
            Verify()
        }
    }

    fun Verify() {
        val price1 = binding.edtPrice1.text.toString().toDoubleOrNull()
        val price2 = binding.edtPrice2.text.toString().toDoubleOrNull()
        val price3 = binding.edtPrice3.text.toString().toDoubleOrNull()

        if (price1 != null && price2 != null && price3 != null) {
            val menor = minOf(price1, price2, price3)

            binding.tvResult.text = when {
                menor == price1 -> "Buy the product 1 for R$$${"%.2f".format(price1)}"
                menor == price2 -> "Buy the product 2 for R$$${"%.2f".format(price2)}"
                menor == price3 -> "Buy the product 3 for R$$${"%.2f".format(price3)}"

                else -> "Enter válid values"
            }
        } else {
            binding.tvResult.text = "Enter válid values"
        }
    }
}