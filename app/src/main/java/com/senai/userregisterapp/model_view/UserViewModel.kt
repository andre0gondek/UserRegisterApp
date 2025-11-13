package com.senai.userregisterapp.model_view

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.senai.userregisterapp.database.AppDatabase
import com.senai.userregisterapp.model.User
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    // Acesso ao DAO através do Singleton do Database
    private val userDao = AppDatabase.getDatabase(application).userDao()
    val allUsers: LiveData<List<User>> = userDao.getAllUsers()


    // Função para inserir um usuário, chamada pela View (MainActivity)
    // viewModelScope: garante que a coroutine será cancelada se o ViewModel for destruído.
    fun insertUser(user: User) {
        viewModelScope.launch {
            try {
                userDao.insert(user)
                // Log para verificar se a inserção ocorreu
                Log.i("UserViewModel", "Usuário ${user.name} inserido com sucesso!")
            } catch (e: Exception) {
                Log.e("UserViewModel", "Erro ao inserir usuário: ${e.message}")
            }
        }
    }
}
