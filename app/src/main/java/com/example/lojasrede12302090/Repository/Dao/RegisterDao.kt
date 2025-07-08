package com.example.lojasrede12302090.Repository.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.lojasrede12302090.Model.User

@Dao
interface RegisterDao {

    @Insert
    fun insertUser(user: User): Long

    @Query("SELECT * FROM User WHERE id = :id")
    fun get(id: Int): User

    @Query("SELECT * FROM User")
    fun getAll(): List<User>

    @Query("SELECT * FROM User WHERE email = :email AND pass = :pass LIMIT 1")
    fun findByLoginAndPassword(email: String, pass: String): User?
}
