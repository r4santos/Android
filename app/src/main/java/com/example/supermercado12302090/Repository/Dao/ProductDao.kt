package com.example.supermercado12302090.Repository.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.supermercado12302090.Model.Product

@Dao
interface ProductDao {
    @Insert
    fun insertUser(user: Product): Long
    @Update
    fun updateUser(user: Product): Int
    @Delete
    fun deleteUser(user: Product): Int
    @Query("SELECT * FROM supermercado WHERE id = :id")
    fun get(id: Int): Product
    @Query("SELECT * FROM supermercado")
    fun getAll(): List<Product>
}