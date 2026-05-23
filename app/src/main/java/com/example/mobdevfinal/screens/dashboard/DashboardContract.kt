package com.example.mobdevfinal.screens.dashboard

import com.example.mobdevfinal.data.models.Report

interface DashboardContract {
    interface View {
        fun displayReports(reports: List<Report>)
        fun showMessage(message: String)
        fun navigateToAddReport()
    }
    
    interface Presenter {
        fun start()
        fun onAddReportClicked()
        fun onReportClicked(report: Report)
    }
}