package com.example.musclegym

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.musclegym.Model.Suplemento
import com.example.musclegym.Repository.AppDataBase

class MainActivity : AppCompatActivity() {

    private lateinit var edtName: EditText
    private lateinit var edtDesc: EditText
    private lateinit var edtPrice: EditText
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtName = findViewById(R.id.edtName)
        edtDesc = findViewById(R.id.edtDesc)
        edtPrice = findViewById(R.id.edtPrice)
        btnRegister = findViewById(R.id.btnRegister)

        btnRegister.setOnClickListener {
            registerSup()
        }
    }

    private fun registerSup(){
        val name = edtName.text.toString().trim()
        val desc = edtDesc.text.toString().trim()
        val price = edtPrice.text.toString().trim()

        if(name.isEmpty()){
            edtName.error = "Campo obrigatório"
            return
        }

        if(desc.isEmpty()){
            edtDesc.error = "Campo obrigatório"
            return
        }

        if(price.isEmpty()){
            edtPrice.error = "Campo obrigatório"
            return
        }

        val supDataBase = AppDataBase.getDataBase(this).suplementoDAO()
        val RetornoIsert = supDataBase.insertUser(Suplemento().apply {
            this.nome = name
            this.descricao = desc
            this.preco = price
        })

        val intent = Intent(this, DetalhesActivity::class.java).apply {
            putExtra("name", name)
            putExtra("desc", desc)
            putExtra("price", price)
        }

        startActivity(intent)
        Toast.makeText(this, "Suplemento cadastrado com sucesso!", Toast.LENGTH_LONG).show()

        clearFields()

    }

    private fun clearFields() {
        edtName.text.clear()
        edtDesc.text.clear()
        edtPrice.text.clear()
    }
}