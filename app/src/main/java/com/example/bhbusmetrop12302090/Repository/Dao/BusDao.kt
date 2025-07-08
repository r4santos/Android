package com.example.bhbusmetrop12302090.Repository.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.bhbusmetrop12302090.Model.Bus

@Dao
interface BusDao {
    @Insert
    fun insertUser(bus: Bus): Long
    @Update
    fun updateUser(bus: Bus): Int
    @Delete
    fun deleteUser(bus: Bus): Int
    @Query("SELECT * FROM Bus WHERE id = :id")
    fun get(id: Int): Bus
    @Query("SELECT * FROM Bus")
    fun getAll(): List<Bus>
}