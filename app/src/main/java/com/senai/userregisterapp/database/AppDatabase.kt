package com.senai.userregisterapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.senai.userregisterapp.model.User

// 1. @Database: Lista as entidades e define a versão do banco.
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // 2. O Room precisa saber como acessar o DAO.
    abstract fun userDao(): UserDao

    // 3. Companion Object para criar o Singleton (garantir que só haja uma instância do banco).
    companion object {
        @Volatile // Garante que o valor seja sempre o mais atualizado.
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // Se a instância for nula, cria uma nova.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "user_database" // Nome do arquivo do banco de dados
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
