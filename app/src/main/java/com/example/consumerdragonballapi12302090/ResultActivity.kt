package com.example.consumerdragonballapi12302090

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.consumerdragonballapi12302090.model.DragonBallApi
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

        val nameTextView = findViewById<TextView>(R.id.nameTv)
        val kiTextView = findViewById<TextView>(R.id.kiTv)
        val raceTextView = findViewById<TextView>(R.id.raceTv)
        val genderTextView = findViewById<TextView>(R.id.genderTv)
        val descriptionTextView = findViewById<TextView>(R.id.descriptionTv)
        val backButton = findViewById<Button>(R.id.backBtn)

        val id = intent.getStringExtra("ID_EXTRA")

        if (id != null) {

            val viaCepApi = RetrofitHelper.getInstance().create(DragonBallApi::class.java)

            GlobalScope.launch (Dispatchers.IO) {
                try {
                    val response = viaCepApi.getDragonBall(id)

                    if (response.isSuccessful) {
                        val Dragon = response.body()

                        Log.d("RETORNO: ", Dragon.toString())

                        withContext(Dispatchers.Main) {
                            nameTextView.text = Dragon?.name
                            kiTextView.text = Dragon?.ki
                            raceTextView.text = Dragon?.race
                            genderTextView.text = Dragon?.gender
                            descriptionTextView.text = Dragon?.description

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