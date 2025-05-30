package com.example.cadastropets.repository.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.cadastropets.model.UserModel

@Dao
interface UserDao {
    @Insert
    fun insertUser(user: UserModel): Long
    @Update
    fun updateUser(user: UserModel): Int
    @Delete
    fun deleteUser(user: UserModel): Int
    @Query("SELECT * FROM User WHERE user_id = :id")
    fun get(id: Int): UserModel
    @Query("SELECT * FROM User")
    fun getAll(): List<UserModel>
}