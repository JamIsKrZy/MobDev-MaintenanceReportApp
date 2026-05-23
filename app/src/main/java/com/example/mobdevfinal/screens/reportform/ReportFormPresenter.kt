package com.example.mobdevfinal.screens.reportform

import com.example.mobdevfinal.data.models.Report
import com.example.mobdevfinal.data.repositories.ReportRepository
import com.example.mobdevfinal.data.repositories.UserRepository
import java.text.SimpleDateFormat
import java.util.*

class ReportFormPresenter(private val view: ReportFormContract.View) : ReportFormContract.Presenter {
    
    private var isEditMode = false
    private var existingReport: Report? = null

    override fun loadReport(reportId: Int) {
        if (reportId != -1) {
            existingReport = ReportRepository.getReportById(reportId)
            existingReport?.let {
                isEditMode = true
                view.showReportData(it)
            }
        }
    }

    override fun saveReport(id: Int, title: String, location: String, description: String, imageUrl: String?) {
        if (title.isEmpty() || location.isEmpty() || description.isEmpty()) {
            view.showError("All fields are required")
            return
        }

        val currentUser = UserRepository.getCurrentUser() ?: return
        val date = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date())

        if (isEditMode && existingReport != null) {
            val updatedReport = existingReport!!.copy(
                title = title,
                location = location,
                description = description,
                imageUrl = imageUrl
            )
            ReportRepository.updateReport(updatedReport)
            view.showSuccess("Report updated successfully")
        } else {
            val newReport = Report(
                id = 0, // Repository will assign ID
                title = title,
                location = location,
                description = description,
                datePosted = date,
                imageUrl = imageUrl,
                userId = currentUser.id
            )
            ReportRepository.addReport(newReport)
            view.showSuccess("Report submitted successfully")
        }
        view.finishActivity()
    }
}