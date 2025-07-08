package com.example.userregister.repository.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.userregister.model.user

@Dao
interface userDao {
    @Insert
    fun insertUser(usuario: user): Long
    @Update
    fun updateUser(usuario: user): Int
    @Delete
    fun deleteUser(usuario: user): Int
    @Query("SELECT * FROM user WHERE id = :id")
    fun get(id: Int): user
    @Query("SELECT * FROM user")
    fun getAll(): List<user>
}