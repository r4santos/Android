package com.example.bhbusmetrop12302090.Model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bus")
class Bus {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    @ColumnInfo(name = "name")
    var nome: String = ""

    @ColumnInfo(name = "number")
    var number: String = ""

    @ColumnInfo(name = "color")
    var color: String = ""

    @ColumnInfo(name = "type")
    var type: String = ""

    @ColumnInfo(name = "weight")
    var weight: String = ""
}