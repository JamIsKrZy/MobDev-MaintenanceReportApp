package com.example.mobdevfinal.screens.changepassword

interface ChangePasswordContract {
    interface View {
        fun showSuccess(message: String)
        fun showError(message: String)
        fun finishActivity()
    }

    interface Presenter {
        fun updatePassword(newPass: String, confirmPass: String)
    }
}