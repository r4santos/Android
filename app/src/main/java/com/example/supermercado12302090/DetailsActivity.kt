package com.example.supermercado12302090

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.supermercado12302090.Repository.MarketBD

class DetailsActivity : AppCompatActivity() {

    private lateinit var tvName : TextView
    private lateinit var tvPrice : TextView
    private lateinit var tvQuantity : TextView
    private lateinit var tvDesc : TextView
    private  lateinit var btnBack : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvName = findViewById(R.id.tvName)
        tvPrice = findViewById(R.id.tvPrice)
        tvQuantity = findViewById(R.id.tvQuantity)
        tvDesc = findViewById(R.id.tvDesc)
        btnBack = findViewById(R.id.btnBack)

        val userDatabase = MarketBD.getDataBase(this).ProductDao()
        val returnSelectOne = userDatabase.get(1)

        val name = intent.getStringExtra("NAME")
        val price = intent.getStringExtra("PRICE")
        val quantity = intent.getStringExtra("QUANTITY")
        val desc = intent.getStringExtra("DESC")

        tvName.text = "Name: $name"
        tvPrice.text = "Price: $price"
        tvQuantity.text = "Quantity: $quantity"
        tvDesc.text = "Type: $desc"

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

}