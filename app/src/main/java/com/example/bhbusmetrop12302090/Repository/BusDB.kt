package com.example.bhbusmetrop12302090.Repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.bhbusmetrop12302090.Model.Bus
import com.example.bhbusmetrop12302090.Repository.Dao.BusDao

@Database(entities = [Bus::class], version = 1)
abstract class BusDB: RoomDatabase() {

    abstract fun BusDAO(): BusDao

    companion object{
        private lateinit var INSTANCE: BusDB

        fun getDataBase(context: Context): BusDB{
            if(!::INSTANCE.isInitialized) {
                synchronized(BusDB::class) {
                    INSTANCE =
                        Room.databaseBuilder(context, BusDB::class.java, "busdb").addMigrations(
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