package com.example.mobdevfinal.screens.profile

import com.example.mobdevfinal.data.models.User

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val model: ProfileModel
) : ProfileContract.Presenter {

    override fun start() {
        val user = model.getUserProfile()
        if (user != null) {
            view.displayUserProfile(user)
        } else {
            view.navigateToLogin()
        }
    }

    override fun onLogoutClicked() {
        model.logout()
        view.navigateToLogin()
    }

    override fun onResetPasswordClicked() {
        view.navigateToChangePassword()
    }

    override fun onClearPostsClicked() {
        view.showClearPostsConfirmation()
    }

    override fun confirmClearPosts() {
        val user = model.getUserProfile() ?: return
        model.clearUserReports(user.id)
        view.showMessage("All your reports have been cleared.")
    }
}