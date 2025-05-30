package com.example.cadastropets.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "User")
class UserModel {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "user_id")
    var user_id: Int = 0

    @ColumnInfo(name = "name")
    var name: String = ""

    @ColumnInfo(name = "age")
    var age: Int = 0

    @ColumnInfo(name = "color")
    var color: String = ""

    @ColumnInfo(name = "type")
    var type: String = ""

    @ColumnInfo(name = "weight")
    var weight: Double = 0.0
}