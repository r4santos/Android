package com.example.lojasrede12302090.Repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.lojasrede12302090.Model.User
import com.example.lojasrede12302090.Repository.Dao.RegisterDao

@Database(entities = [User::class], version = 1)
abstract class AppDB: RoomDatabase() {

    abstract fun RegisterDao(): RegisterDao

    companion object{
        private lateinit var INSTANCE: AppDB

        fun getDataBase(context: Context): AppDB{
            if(!::INSTANCE.isInitialized) {
                synchronized(AppDB::class) {
                    INSTANCE =
                        Room.databaseBuilder(context, AppDB::class.java, "Userdb").addMigrations(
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