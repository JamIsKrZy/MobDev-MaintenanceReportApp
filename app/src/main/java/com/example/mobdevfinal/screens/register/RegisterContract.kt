package com.example.mobdevfinal.screens.register

interface RegisterContract {
    interface View {
        fun showLoading()
        fun hideLoading()
        fun showError(message: String)
        fun navigateToDashboard()
        fun navigateToLogin()
    }

    interface Presenter {
        fun register(name: String, email: String, password: String, confirmPass: String)
    }
}