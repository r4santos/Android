package com.example.locadoraveiculos12302090.repository.dao
import VeiculoModel
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface VeiculoDao {
    @Insert
    fun insertUser(user: VeiculoModel): Long
    @Update
    fun updateUser(user: VeiculoModel): Int
    @Delete
    fun deleteUser(user: VeiculoModel): Int
    @Query("SELECT * FROM veiculos WHERE id = :id")
    fun get(id: Int): VeiculoModel
    @Query("SELECT * FROM veiculos")
    fun getAll(): List<VeiculoModel>
}