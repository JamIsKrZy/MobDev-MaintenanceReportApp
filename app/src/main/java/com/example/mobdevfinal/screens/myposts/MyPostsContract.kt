package com.example.mobdevfinal.screens.myposts

import com.example.mobdevfinal.data.models.Report

interface MyPostsContract {
    interface View {
        fun displayUserReports(reports: List<Report>)
        fun showMessage(message: String)
        fun showEmptyState()
        fun navigateToEditReport(reportId: Int)
    }
    
    interface Presenter {
        fun start()
        fun onReportClicked(report: Report)
    }
}