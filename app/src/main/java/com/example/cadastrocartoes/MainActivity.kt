package com.example.cadastrocartoes

import android.content.Intent
import android.os.Bundle
import android.telecom.Call.Details
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadastrocartoes.Model.CardModel
import com.example.cadastrocartoes.Repository.AppDataBase

class MainActivity : AppCompatActivity() {

    private lateinit var edtCardNumber: EditText
    private lateinit var edtHolder: EditText
    private lateinit var edtExpiry: EditText
    private lateinit var edtCvv: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtCardNumber = findViewById(R.id.etCardNumber)
        edtHolder = findViewById(R.id.etCardHolder)
        edtExpiry = findViewById(R.id.etExpiry)
        edtCvv = findViewById(R.id.etCvv)
        btnSave = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            registerCard()
        }
    }

    private fun registerCard(){
        val cardNumber = edtCardNumber.text.toString().trim()
        val holder = edtHolder.text.toString().trim()
        val expiry = edtExpiry.text.toString().trim()
        val cvv = edtCvv.text.toString().trim()

        if(cardNumber.isEmpty()){
            edtCardNumber.error = "Campo obrigatório"
            return
        }

        if(holder.isEmpty()){
            edtCardNumber.error = "Campo obrigatório"
            return
        }

        if(expiry.isEmpty()){
            edtCardNumber.error = "Campo obrigatório"
            return
        }

        if(cvv.isEmpty()){
            edtCardNumber.error = "Campo obrigatório"
            return
        }

        val cardDataBase = AppDataBase.getDataBase(this).CardDao()

        val RetornoIsert = cardDataBase.insertCard(CardModel().apply {
            this.number_card = cardNumber
            this.holder = holder
            this.cvv = cvv
            this.expiration_date = expiry        })

        val intent = Intent(this, DatailsActivity::class.java).apply {
            putExtra("number", cardNumber)
            putExtra("holder", holder)
            putExtra("expiry", expiry)
            putExtra("cvv", cvv)
        }

        startActivity(intent)

        Toast.makeText(this, "Cartão cadastrado com sucesso!", Toast.LENGTH_LONG).show()

        clearFields()
    }

    private fun clearFields() {
        edtCardNumber.text.clear()
        edtHolder.text.clear()
        edtExpiry.text.clear()
        edtCvv.text.clear()
    }
}