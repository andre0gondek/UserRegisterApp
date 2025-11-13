package com.senai.userregisterapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.senai.userregisterapp.model.User
import com.senai.userregisterapp.model_view.UserViewModel

class MainActivity : AppCompatActivity() {

    // 1. Inicialização do ViewModel (Jetpack)
    private val userViewModel: UserViewModel by viewModels()

    // 2. Declaração dos componentes da UI
    private lateinit var editTextName: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Conexão dos componentes
        editTextName = findViewById(R.id.editTextName)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPassword = findViewById(R.id.editTextPassword)
        buttonRegister = findViewById(R.id.buttonRegister)

        // 🔹 Novo botão: "Ver Usuários Cadastrados"
        val buttonList = findViewById<Button>(R.id.buttonListUsers)
        buttonList.setOnClickListener {
            startActivity(Intent(this, UserListActivity::class.java))
        }

        // Botão de cadastrar
        buttonRegister.setOnClickListener {
            registerUser()
        }
    }


    private fun registerUser() {
        // 5. Coleta e Validação dos Dados
        val name = editTextName.text.toString().trim()
        val email = editTextEmail.text.toString().trim()
        val password = editTextPassword.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            return
        }

        // 6. Criação do Objeto User
        val newUser = User(name = name, email = email, password = password)

        // 7. Chamada do ViewModel para Inserção no Banco
        userViewModel.insertUser(newUser)

        // 8. Feedback e Limpeza da UI
        Toast.makeText(this, "Usuário $name cadastrado com sucesso!", Toast.LENGTH_LONG).show()
        clearFields()
    }

    private fun clearFields() {
        editTextName.text.clear()
        editTextEmail.text.clear()
        editTextPassword.text.clear()
    }
}
