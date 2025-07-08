package com.example.bhbusmetrop12302090

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bhbusmetrop12302090.Model.Bus
import com.example.bhbusmetrop12302090.Repository.BusDB

class MainActivity : AppCompatActivity() {

    private lateinit var etName : EditText
    private lateinit var etNumber : EditText
    private lateinit var etColor : EditText
    private lateinit var etType : EditText
    private lateinit var etWeight : EditText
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
        etNumber = findViewById(R.id.edtNumber)
        etColor = findViewById(R.id.edtColor)
        etType = findViewById(R.id.edtType)
        etWeight = findViewById(R.id.edtWeight)
        btnSendData = findViewById(R.id.btnSendData)

        btnSendData.setOnClickListener {
            busRegister()
        }
    }

    private fun busRegister() {
        val name = etName.text.toString().trim()
        val number = etNumber.text.toString().trim()
        val color = etColor.text.toString().trim()
        val type = etType.text.toString().trim()
        val weight = etWeight.text.toString().trim()

        if (name.isEmpty() || number.isEmpty() || color.isEmpty() || type.isEmpty() || weight.isEmpty()){
            Toast.makeText(this,"Complete all sections, please",Toast.LENGTH_SHORT)
                .show()
            return
        }

        val busDB = BusDB.getDataBase(this).BusDAO()

        busDB.insertUser(Bus().apply {
            this.nome = name
            this.number = number
            this.color = color
            this.type = type
            this.weight = weight
        })

        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra("NAME", name)
            putExtra("NUMBER", number)
            putExtra("COLOR", color)
            putExtra("TYPE", type)
            putExtra("WEIGHT", weight)
        }

        startActivity(intent)

        etName.text.clear()
        etNumber.text.clear()
        etColor.text.clear()
        etType.text.clear()
        etWeight.text.clear()
    }
}