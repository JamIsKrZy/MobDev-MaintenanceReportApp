package com.example.mobdevfinal.data.models

data class User(
    val id: Int,
    val name: String,
    val email: String,
    var password: String = "password123",
    val profileImage: String? = null,
    val isAdmin: Boolean = false
)