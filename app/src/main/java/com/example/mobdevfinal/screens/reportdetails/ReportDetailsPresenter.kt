package com.example.mobdevfinal.screens.reportdetails

import com.example.mobdevfinal.data.repositories.ReportRepository
import com.example.mobdevfinal.data.repositories.UserRepository

class ReportDetailsPresenter(private val view: ReportDetailsContract.View) : ReportDetailsContract.Presenter {

    override fun start(reportId: Int) {
        val report = ReportRepository.getReportById(reportId)
        if (report != null) {
            view.displayReport(report)
            val currentUser = UserRepository.getCurrentUser()
            view.showAdminControls(currentUser?.isAdmin == true)
        } else {
            view.showMessage("Report not found")
        }
    }

    override fun addComment(reportId: Int, text: String) {
        if (text.isBlank()) return
        ReportRepository.addComment(reportId, text)
        view.clearCommentInput()
        start(reportId) // Refresh
    }

    override fun updateStatus(reportId: Int, newStatus: String, adminComment: String) {
        ReportRepository.updateReportStatus(reportId, newStatus, adminComment.ifBlank { null })
        view.showMessage("Status updated to $newStatus")
        start(reportId) // Refresh
    }
}