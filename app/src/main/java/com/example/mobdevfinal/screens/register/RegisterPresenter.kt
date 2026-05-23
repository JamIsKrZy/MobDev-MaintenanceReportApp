package com.example.mobdevfinal.screens.register

import com.example.mobdevfinal.data.repositories.UserRepository

class RegisterPresenter(private val view: RegisterContract.View) : RegisterContract.Presenter {
    override fun register(name: String, email: String, password: String, confirmPass: String) {
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            view.showError("All fields are required")
            return
        }
        if (password != confirmPass) {
            view.showError("Passwords do not match")
            return
        }
        
        view.showLoading()
        val success = UserRepository.register(name, email, password)
        view.hideLoading()
        
        if (success) {
            view.navigateToDashboard()
        } else {
            view.showError("Registration failed. Email might already be in use.")
        }
    }
}