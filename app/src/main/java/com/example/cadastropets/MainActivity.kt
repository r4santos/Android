package com.example.cadastropets

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadastropets.model.UserModel
import com.example.cadastropets.repository.UserDataBase

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userDataBase = UserDataBase.getDataBase(this).userDAO()

//        val create = userDataBase.insertUser(UserModel().apply {
//            this.name = "aa"
//            this.age = 4
//            this.color = "Black"
//            this.type = "Cat"
//            this.weight = 6.6
//        })

//      val update = userDataBase.updateUser(UserModel().apply {
//            this.user_id = 1
//            this.name = "Tico"
//            this.age = 15
//            this.color = "White"
//            this.type = "Dog"
//            this.weight = 10.1
//        })

        val delete = userDataBase.deleteUser(UserModel().apply {
            this.user_id = 6
        })

        val read = userDataBase.getAll()

        for(item in read){
            Log.d("Retorno Multiplo", "user_id: ${item.user_id}, name: ${item.name}, age: ${item.age}, color: ${item.color}, type: ${item.type}, weight: ${item.weight}")
        }
    }
}