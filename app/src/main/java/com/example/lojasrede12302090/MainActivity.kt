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
import com.example.lojasrede12302090.Repository.AppDB
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var etLogin: EditText
    private lateinit var etPass: EditText
    private lateinit var btnRegister: Button
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etLogin = findViewById(R.id.edtLogin)
        etPass = findViewById(R.id.edtPassword)
        btnRegister = findViewById(R.id.btnRegister)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            login()
        }

        btnRegister.setOnClickListener {
            register()
        }
    }

    private fun login() {
        val email = etLogin.text.toString().trim()
        val pass = etPass.text.toString().trim()

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        Thread {
            val userDao = AppDB.getDataBase(this).RegisterDao()
            val user = userDao.findByLoginAndPassword(email, pass)

            runOnUiThread {
                if (user != null) {
                    Toast.makeText(this, "Login bem-sucedido!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, BemVindoActivity::class.java).apply {
                        putExtra("USER_NAME", user.name)
                    }
                    startActivity(intent)

                    etLogin.text.clear()
                    etPass.text.clear()
                } else {
                    Toast.makeText(this, "Login ou senha inválidos", Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }

    private fun register() {
        val intent = Intent(this, CadastroActivity::class.java)
        startActivity(intent)
    }
}
