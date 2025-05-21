package com.example.fitnerd

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fitnerd.databinding.ActivityMainBinding
import android.util.Log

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

        fun Exibir_dados(){
            val nome = binding.edtNome.text.toString()
            val email = binding.edtEmail.text.toString()
            val idade = binding.edtIdade.text.toString()
            val senha = binding.edtSenha.text.toString()

            val Select_sexo = binding.rgSexo.checkedRadioButtonId
            val sexo = if (Select_sexo != -1) {
                val radioButton = findViewById<RadioButton>(Select_sexo)
                radioButton.text.toString()
            } else {
                "Nada selecionado"
            }

            Log.d("info-cliente", "Nome: ${nome}")
            Log.d("info-cliente", "Email: ${email}")
            Log.d("info-cliente", "Idade: ${idade}")
            Log.d("info-cliente", "Senha: ${senha}")
            Log.d("info-cliente", "Sexo: ${sexo}")
        }

        binding.btnCadastrar.setOnClickListener {
            Exibir_dados()
        }
    }
}