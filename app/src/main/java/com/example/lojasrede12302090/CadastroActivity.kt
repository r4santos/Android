package com.example.lojasrede12302090

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.lojasrede12302090.Model.User
import com.example.lojasrede12302090.Repository.AppDB
import kotlinx.coroutines.launch

class CadastroActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPass: EditText
    private lateinit var btRegister: Button
    private lateinit var btBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etName = findViewById(R.id.edtName)
        etEmail = findViewById(R.id.edtEmail)
        etPass = findViewById(R.id.edtPassword)
        btRegister = findViewById(R.id.btnRegister)
        btBack = findViewById(R.id.btnBack)

        btRegister.setOnClickListener {
            userRegister()
        }

        btBack.setOnClickListener {
            finish()
        }
    }

    private fun userRegister() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPass.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        Thread {
            val userDao = AppDB.getDataBase(this).RegisterDao()

            val newUser = User().apply {
                this.name = name
                this.email = email
                this.pass = password
            }
            userDao.insertUser(newUser)

            runOnUiThread {
                Toast.makeText(this, "Usuário cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }.start()
    }
}
