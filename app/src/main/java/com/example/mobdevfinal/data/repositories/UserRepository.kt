package com.example.mobdevfinal.data.repositories

import com.example.mobdevfinal.data.models.User

object UserRepository {
    private val users = mutableListOf(
        User(1, "John Doe", "johndoe@cit.edu", "password123"),
        User(2, "Admin User", "admin@cit.edu", "admin123", isAdmin = true)
    )
    private var currentUser: User? = users[0]

    fun getCurrentUser(): User? = currentUser

    fun login(email: String, password: String): Boolean {
        val user = users.find { it.email == email && it.password == password }
        if (user != null) {
            currentUser = user
            return true
        }
        return false
    }

    fun register(name: String, email: String, password: String): Boolean {
        if (users.any { it.email == email }) return false
        val newUser = User(users.size + 1, name, email, password)
        users.add(newUser)
        currentUser = newUser
        return true
    }

    fun updatePassword(newPassword: String): Boolean {
        currentUser?.let {
            it.password = newPassword
            return true
        }
        return false
    }

    fun logout() {
        currentUser = null
    }
}