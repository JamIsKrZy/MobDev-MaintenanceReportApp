package com.example.mobdevfinal.screens.login

class LoginPresenter(
    private val view: LoginContract.View,
    private val model: LoginModel
) : LoginContract.Presenter {

    override fun onLoginClicked(username: String, password: String) {
        if (username.isEmpty() || password.isEmpty()) {
            view.showErrorMessage("Fields cannot be empty")
            return
        }

        view.showLoading()
        val success = model.authenticate(username, password)
        view.hideLoading()

        if (success) {
            view.navigateToDashboard()
        } else {
            view.showErrorMessage("Invalid credentials")
        }
    }

    override fun onRegisterClicked() {
        view.navigateToRegister()
    }
}