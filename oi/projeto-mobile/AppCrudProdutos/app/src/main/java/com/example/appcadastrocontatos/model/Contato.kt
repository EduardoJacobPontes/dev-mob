package com.example.appcadastrocontatos.model

data class Contato(
    val id: Long? = null,
    val nome: String,
    val telefone: String,
    val email: String
)