package com.example.roomapp12302090.Repository.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.roomapp12302090.Model.UsuarioModel

@Dao
interface UsuarioDao {
    @Insert
    fun insertUser(usuario: UsuarioModel): Long
    @Update
    fun updateUser(usuario: UsuarioModel): Int
    @Delete
    fun deleteUser(usuario: UsuarioModel): Int
    @Query("SELECT * FROM Usuario WHERE id_usuario = :id")
    fun get(id: Int): UsuarioModel
    @Query("SELECT * FROM Usuario")
    fun getAll(): List<UsuarioModel>
}