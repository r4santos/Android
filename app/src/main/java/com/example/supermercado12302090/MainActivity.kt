package com.example.supermercado12302090

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.supermercado12302090.Model.Product
import com.example.supermercado12302090.Repository.MarketBD
import com.example.supermercado12302090.Repository.Dao.ProductDao

class MainActivity : AppCompatActivity() {

    private lateinit var etName : EditText
    private lateinit var etPrice : EditText
    private lateinit var etQuantity : EditText
    private lateinit var etDesc : EditText
    private lateinit var btnSendData : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etName = findViewById(R.id.edtName)
        etPrice = findViewById(R.id.edtPrice)
        etQuantity = findViewById(R.id.edtQuantity)
        etDesc = findViewById(R.id.edtDesc)
        btnSendData = findViewById(R.id.btnSendData)

        btnSendData.setOnClickListener {
            busRegister()
        }
    }

    private fun busRegister() {
        val name = etName.text.toString().trim()
        val price = etPrice.text.toString().trim()
        val quantity = etQuantity.text.toString().trim()
        val desc = etDesc.text.toString().trim()

        if (name.isEmpty() || price.isEmpty() || quantity.isEmpty() || desc.isEmpty()){
            Toast.makeText(this,"Complete all sections, please", Toast.LENGTH_SHORT)
                .show()
            return
        }

        val marketDB = MarketBD.getDataBase(this).ProductDao()

        marketDB.insertUser(Product().apply {
            this.name = name
            this.price = price
            this.quantity = quantity
            this.description = desc
        })

        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra("NAME", name)
            putExtra("PRICE", price)
            putExtra("QUANTITY", quantity)
            putExtra("DESC", desc)
        }

        startActivity(intent)

        etName.text.clear()
        etPrice.text.clear()
        etQuantity.text.clear()
        etDesc.text.clear()
    }
}