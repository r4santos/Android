package com.example.bhbusmetrop12302090

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bhbusmetrop12302090.Repository.BusDB

class DetailsActivity : AppCompatActivity() {

    private lateinit var tvName : TextView
    private lateinit var tvNumber : TextView
    private lateinit var tvColor : TextView
    private lateinit var tvType : TextView
    private lateinit var tvWeight : TextView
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
        tvNumber = findViewById(R.id.tvNumber)
        tvColor = findViewById(R.id.tvColor)
        tvType = findViewById(R.id.tvType)
        tvWeight = findViewById(R.id.tvWeight)
        btnBack = findViewById(R.id.btnBack)

        val userDatabase = BusDB.getDataBase(this).BusDAO()
        val returnSelectOne = userDatabase.get(1)

        val name = intent.getStringExtra("NAME")
        val number = intent.getStringExtra("NUMBER")
        val color = intent.getStringExtra("COLOR")
        val type = intent.getStringExtra("TYPE")
        val weight = intent.getStringExtra("WEIGHT")

        tvName.text = "Name: $name"
        tvNumber.text = "Number: $number"
        tvColor.text = "Color: $color"
        tvType.text = "Type: $type"
        tvWeight.text = "Weight: $weight"

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

}