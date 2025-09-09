package com.example.cadastrocartoes.Repository.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.cadastrocartoes.Model.CardModel

@Dao
interface CardDao {
    @Insert
    fun insertCard(user: CardModel): Long
    @Update
    fun updateCard(user: CardModel): Int
    @Delete
    fun deleteCard(user: CardModel): Int
    @Query("SELECT * FROM card WHERE id = :id")
    fun get(id: Int): CardModel
    @Query("SELECT * FROM card")
    fun getAll(): List<CardModel>
}