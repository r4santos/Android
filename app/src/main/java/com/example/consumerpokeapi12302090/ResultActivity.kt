package com.example.consumerpokeapi12302090

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.consumerpokeapi12302090.model.PokemonApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val idTextView = findViewById<TextView>(R.id.idTv)
        val nameTextView = findViewById<TextView>(R.id.nameTv)
        val heightTextView = findViewById<TextView>(R.id.heightTv)
        val weightTextView = findViewById<TextView>(R.id.weightTv)
        val backButton = findViewById<Button>(R.id.backBtn)


        val name = intent.getStringExtra("NAME_EXTRA")

        if (name != null) {

            val viaCepApi = RetrofitHelper.getInstance().create(PokemonApi::class.java)

            GlobalScope.launch (Dispatchers.IO) {
                try {
                    val response = viaCepApi.getPokemon(name)

                    if (response.isSuccessful) {
                        val Poke = response.body()

                        Log.d("RETORNO: ", Poke.toString())

                        withContext(Dispatchers.Main) {
                            idTextView.text = Poke?.id
                            nameTextView.text = Poke?.name
                            heightTextView.text = Poke?.height
                            weightTextView.text = Poke?.weight
                        }
                    }
                    else {
                        withContext(Dispatchers.Main) {
                            nameTextView.text = "Erro: ${response.code()}"
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        nameTextView.text = "Ocorreu um erro: ${e.message}"
                    }
                }
            }
        }

        backButton.setOnClickListener{
            onBackPressed()
        }
    }
}