package com.example.mobdevfinal.screens.login

import com.example.mobdevfinal.data.repositories.UserRepository

class LoginModel {
    fun authenticate(username: String, password: String): Boolean {
        return UserRepository.login(username, password)
    }
}