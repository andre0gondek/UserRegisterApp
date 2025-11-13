package com.senai.userregisterapp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// 1. @Entity: Marca a classe como uma tabela do Room.
@Entity(tableName = "user_table")
data class User(
    // 2. @PrimaryKey: Define a chave primária. autoGenerate = true faz o Room gerar o ID automaticamente.
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // 3. @ColumnInfo: Opcional, permite renomear a coluna no banco.
    @ColumnInfo(name = "user_name")
    val name: String,

    @ColumnInfo(name = "user_email")
    val email: String,

    @ColumnInfo(name = "user_password")
    val password: String
) {
}
