package com.example.mobdevfinal.screens.dashboard

import com.example.mobdevfinal.data.models.Report
import com.example.mobdevfinal.data.repositories.ReportRepository

class DashboardModel {
    fun fetchAllReports(): List<Report> {
        return ReportRepository.getAllReports()
    }
}