package com.example.mobdevfinal.screens.profile

import com.example.mobdevfinal.data.models.User
import com.example.mobdevfinal.data.repositories.ReportRepository
import com.example.mobdevfinal.data.repositories.UserRepository

class ProfileModel {
    fun getUserProfile(): User? {
        return UserRepository.getCurrentUser()
    }

    fun logout() {
        UserRepository.logout()
    }

    fun clearUserReports(userId: Int) {
        ReportRepository.clearUserReports(userId)
    }
}