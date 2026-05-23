package com.example.mobdevfinal.screens.reportdetails

import com.example.mobdevfinal.data.models.Report

interface ReportDetailsContract {
    interface View {
        fun displayReport(report: Report)
        fun showMessage(message: String)
        fun clearCommentInput()
        fun showAdminControls(visible: Boolean)
    }

    interface Presenter {
        fun start(reportId: Int)
        fun addComment(reportId: Int, text: String)
        fun updateStatus(reportId: Int, newStatus: String, adminComment: String)
    }
}