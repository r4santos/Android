package com.example.musclegym.Repository.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.musclegym.Model.Suplemento

@Dao
interface suplementoDao {
    @Insert
    fun insertUser(user: Suplemento): Long
    @Update
    fun updateUser(user: Suplemento): Int
    @Delete
    fun deleteUser(user: Suplemento): Int
    @Query("SELECT * FROM suplemento WHERE id = :id")
    fun get(id: Int): Suplemento
    @Query("SELECT * FROM suplemento")
    fun getAll(): List<Suplemento>
}