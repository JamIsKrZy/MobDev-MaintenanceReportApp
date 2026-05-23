package com.example.mobdevfinal.screens.profile

import com.example.mobdevfinal.data.models.User

interface ProfileContract {
    interface View {
        fun displayUserProfile(user: User)
        fun showMessage(message: String)
        fun navigateToLogin()
        fun navigateToChangePassword()
        fun showClearPostsConfirmation()
    }
    
    interface Presenter {
        fun start()
        fun onLogoutClicked()
        fun onResetPasswordClicked()
        fun onClearPostsClicked()
        fun confirmClearPosts()
    }
}