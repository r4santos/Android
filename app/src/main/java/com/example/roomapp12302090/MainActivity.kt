package com.example.roomapp12302090

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.roomapp12302090.Model.UsuarioModel
import com.example.roomapp12302090.Repository.UsuarioDataBase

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

        val usuarioDataBase = UsuarioDataBase.getDataBase(this).usuarioDAO()

//        val retornoInsert = usuarioDataBase.insertUser(UsuarioModel().apply {
//            this.nome = "Rafael Santos"
//            this.idade = 18
//        })
//
//        usuarioDataBase.updateUser(UsuarioModel().apply {
//            this.id_usuario = 2
//            this.nome = "Ana Luiza"
//            this.idade = 17
//        })
//
//        usuarioDataBase.deleteUser(UsuarioModel().apply {
//            this.id_usuario = 3
//        })

        val retornoSelectMultiplo = usuarioDataBase.getAll()

        for(item in retornoSelectMultiplo){
            Log.d("Retorno Multiplo", "id_usuario: ${item.id_usuario}, nome: ${item.nome}, idade: ${item.idade}")
        }
    }
}