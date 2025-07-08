package com.example.supermercado12302090.Model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supermercado")
class Product {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    @ColumnInfo(name = "name")
    var name: String = ""

    @ColumnInfo(name = "price")
    var price: String = ""

    @ColumnInfo(name = "quantity")
    var quantity: String = ""

    @ColumnInfo(name = "description")
    var description: String = ""

}