package com.example.userregister

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.userregister.model.user
import com.example.userregister.repository.AppDataBase

class MainActivity : AppCompatActivity() {

    private lateinit var etName : EditText
    private lateinit var etEmail : EditText
    private lateinit var etPhone : EditText
    private lateinit var btnRegister : Button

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
        etEmail = findViewById(R.id.edtEmail)
        etPhone = findViewById(R.id.edtPhone)
        btnRegister = findViewById(R.id.btnRegister)

        btnRegister.setOnClickListener {
            userRegister()
        }
    }

    private fun userRegister() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()){
            Toast.makeText(this,"Complete all sections, please",Toast.LENGTH_SHORT)
                .show()
            return
        }

        if(!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Insert a valid email, please", Toast.LENGTH_SHORT)
                .show()
            return
        }

        val userDB = AppDataBase.getDataBase(this).userDAO()

        userDB.insertUser(user().apply {
            this.name = name
            this.email = email
            this.phone = phone
        })

        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra("NAME", name)
            putExtra("EMAIL", email)
            putExtra("PHONE", phone)
        }

        startActivity(intent)

        etName.text.clear()
        etEmail.text.clear()
        etPhone.text.clear()
    }
}