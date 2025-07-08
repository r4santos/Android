package com.example.supermercado12302090.Repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.supermercado12302090.Model.Product
import com.example.supermercado12302090.Repository.Dao.ProductDao

@Database(entities = [Product::class], version = 1)
abstract class MarketBD: RoomDatabase() {

    abstract fun ProductDao(): ProductDao

    companion object{
        private lateinit var INSTANCE: MarketBD

        fun getDataBase(context: Context): MarketBD{
            if(!::INSTANCE.isInitialized) {
                synchronized(MarketBD::class) {
                    INSTANCE =
                        Room.databaseBuilder(context, MarketBD::class.java, "mercadobd").addMigrations(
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