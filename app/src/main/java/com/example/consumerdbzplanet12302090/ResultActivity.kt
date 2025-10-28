package com.example.consumerdbzplanet12302090

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.consumerdbzplanet12302090.models.DbzPlanetApi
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
        val descriptionTextView = findViewById<TextView>(R.id.descriptionTv)
        val imageView = findViewById<ImageView>(R.id.imgView)
        val backButton = findViewById<Button>(R.id.backBtn)

        val id = intent.getStringExtra("ID_EXTRA")

        if (id != null) {

            val viaCepApi = RetrofitHelper.getInstance().create(DbzPlanetApi::class.java)

            GlobalScope.launch (Dispatchers.IO) {
                try {
                    val response = viaCepApi.getDbzPlanet(id)

                    if (response.isSuccessful) {
                        val dbz = response.body()

                        Log.d("RETORNO: ", dbz.toString())

                        withContext(Dispatchers.Main) { Glide.with(this@ResultActivity)
                            .load(dbz?.image.toString())
                            .into(imageView)
                            nameTextView.text = dbz?.name
                            descriptionTextView.text = dbz?.description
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