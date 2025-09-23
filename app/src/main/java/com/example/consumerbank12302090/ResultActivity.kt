package com.example.consumerbank12302090

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.consumerbank12302090.model.Bank
import com.example.consumerbank12302090.model.ConsumerBankAPI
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

        val ispbTextView = findViewById<TextView>(R.id.ispbTv)
        val nameTextView = findViewById<TextView>(R.id.nameTv)
        val codeTextView = findViewById<TextView>(R.id.codeTv)
        val fullNameTextView = findViewById<TextView>(R.id.fullNameTv)
        val backButton = findViewById<Button>(R.id.backBtn)

        val code = intent.getStringExtra("CODE_EXTRA")

        if (code != null) {

            val viaCepApi = RetrofitHelper.getInstance().create(ConsumerBankAPI::class.java)

            GlobalScope.launch (Dispatchers.IO) {
                try {
                    val response = viaCepApi.getBank(code)

                    if (response.isSuccessful) {
                        val Bank = response.body()

                        Log.d("RETORNO: ", Bank.toString())

                        withContext(Dispatchers.Main) {
                            ispbTextView.text = Bank?.ispb
                            nameTextView.text = Bank?.name
                            codeTextView.text = Bank?.code
                            fullNameTextView.text = Bank?.fullName

                        }
                    }
                    else {
                        withContext(Dispatchers.Main) {
                            ispbTextView.text = "Erro: ${response.code()}"
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        ispbTextView.text = "Ocorreu um erro: ${e.message}"
                    }
                }
            }

            codeTextView.text = code
        }

        backButton.setOnClickListener{
            onBackPressed()
        }
    }
}