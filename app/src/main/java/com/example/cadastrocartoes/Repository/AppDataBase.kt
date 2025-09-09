package com.example.cadastrocartoes.Repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.cadastrocartoes.Model.CardModel
import com.example.cadastrocartoes.Repository.Dao.CardDao

@Database(entities = [CardModel::class], version = 1)
abstract class AppDataBase: RoomDatabase() {

    abstract fun CardDao(): CardDao

    companion object{
        private lateinit var INSTANCE: AppDataBase

        fun getDataBase(context: Context): AppDataBase{
            if(!::INSTANCE.isInitialized) {
                synchronized(AppDataBase::class) {
                    INSTANCE =
                        Room.databaseBuilder(context, AppDataBase::class.java, "CARDdb").addMigrations(
                            MIGRATION_1_2, MIGRATION_2_3).allowMainThreadQueries().build()
                }
            }
            return INSTANCE
        }

        private val MIGRATION_1_2: Migration = object : Migration(1, 2){
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("")
            }
        }

        private val MIGRATION_2_3: Migration = object : Migration(2, 3){
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("")
            }
        }

    }

}