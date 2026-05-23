package com.example.mobdevfinal.screens.changepassword

import com.example.mobdevfinal.data.repositories.UserRepository

class ChangePasswordPresenter(private val view: ChangePasswordContract.View) : ChangePasswordContract.Presenter {
    override fun updatePassword(newPass: String, confirmPass: String) {
        if (newPass.isEmpty()) {
            view.showError("Password cannot be empty")
            return
        }
        if (newPass != confirmPass) {
            view.showError("Passwords do not match")
            return
        }

        val success = UserRepository.updatePassword(newPass)
        if (success) {
            view.showSuccess("Password updated successfully")
            view.finishActivity()
        } else {
            view.showError("Failed to update password")
        }
    }
}