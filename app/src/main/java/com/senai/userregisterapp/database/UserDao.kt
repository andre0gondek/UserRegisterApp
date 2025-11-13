package com.senai.userregisterapp.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.senai.userregisterapp.model.User

// 2. @Insert: Método para inserir um novo usuário.
// onConflict = OnConflictStrategy.IGNORE: Se o usuário já existir, apenas ignora a inserção.
@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)
    // A palavra 'suspend' indica que esta é uma função de coroutine.

    // Desafio Extra: Método para ler todos os usuários
    @Query("SELECT * FROM user_table ORDER BY user_name ASC")
    fun getAllUsers(): LiveData<List<User>>
}