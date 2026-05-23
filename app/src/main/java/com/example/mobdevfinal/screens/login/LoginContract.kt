package com.example.mobdevfinal.screens.login

interface LoginContract {
    interface View {
        fun showLoading()
        fun hideLoading()
        fun navigateToDashboard()
        fun navigateToRegister()
        fun showErrorMessage(message: String)
    }
    
    interface Presenter {
        fun onLoginClicked(username: String, password: String)
        fun onRegisterClicked()
    }
}