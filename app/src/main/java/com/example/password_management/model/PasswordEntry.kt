package com.example.password_management.model

data class PasswordEntry(
    val id: String = "",
    val siteName: String = "",
    val username: String = "",
    val password: String = "",
    val category: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
