package com.example.cadastrocartoes.Model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "card")
class CardModel {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    @ColumnInfo(name = "number_card")
    var number_card: String = ""

    @ColumnInfo(name = "holder")
    var holder: String = ""

    @ColumnInfo(name = "cvv")
    var cvv: String = ""

    @ColumnInfo(name = "expiration_date")
    var expiration_date: String = ""
}