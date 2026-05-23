package com.example.mobdevfinal.screens.myposts

import com.example.mobdevfinal.data.models.Report
import com.example.mobdevfinal.data.repositories.ReportRepository
import com.example.mobdevfinal.data.repositories.UserRepository

class MyPostsModel {
    fun fetchUserReports(): List<Report> {
        val user = UserRepository.getCurrentUser() ?: return emptyList()
        return ReportRepository.getReportsByUser(user.id)
    }
}