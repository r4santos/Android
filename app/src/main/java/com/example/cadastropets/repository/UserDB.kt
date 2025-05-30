package com.example.cadastropets.repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.cadastropets.model.UserModel
import com.example.cadastropets.repository.dao.UserDao

@Database(entities = [UserModel::class], version = 1)
abstract class UserDataBase: RoomDatabase() {

    abstract fun userDAO(): UserDao//Referência de UsuarioDAO, pois iremos selecionar essa classe por meio da instancia do banco

    companion object{
        private lateinit var INSTANCE: UserDataBase

        fun getDataBase(context: Context): UserDataBase{
            if(!::INSTANCE.isInitialized) {
                synchronized(UserDataBase::class) {
                    INSTANCE =
                        Room.databaseBuilder(context, UserDataBase::class.java, "userdb").addMigrations(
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