package com.example.mobdevfinal.data.repositories

import com.example.mobdevfinal.data.models.Comment
import com.example.mobdevfinal.data.models.Report
import java.text.SimpleDateFormat
import java.util.*

object ReportRepository {
    private val reports = mutableListOf(
        Report(1, "Broken Ceiling Fan", "The fan in room 302 is making a loud noise.", "Room 302, Building A", "Oct 24, 2023", null, 1, "Pending"),
        Report(2, "Leaking Pipe", "Water is leaking from the ceiling in the hallway.", "Hallway, 2nd Floor", "Oct 25, 2023", null, 1, "Under Review"),
        Report(3, "Broken Window", "Window glass is shattered in the laboratory.", "Physics Lab", "Oct 26, 2023", null, 1, "Resolved")
    )

    fun getAllReports(): List<Report> = reports

    fun getReportsByUser(userId: Int): List<Report> {
        return reports.filter { it.userId == userId }
    }

    fun getReportById(id: Int): Report? {
        return reports.find { it.id == id }
    }

    fun addReport(report: Report) {
        val newId = (reports.maxOfOrNull { it.id } ?: 0) + 1
        reports.add(0, report.copy(id = newId))
    }

    fun updateReport(updatedReport: Report) {
        val index = reports.indexOfFirst { it.id == updatedReport.id }
        if (index != -1) {
            reports[index] = updatedReport
        }
    }

    fun updateReportStatus(reportId: Int, newStatus: String, adminComment: String?) {
        val report = getReportById(reportId) ?: return
        report.status = newStatus
        
        adminComment?.let {
            val user = UserRepository.getCurrentUser() ?: return@let
            val date = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date())
            val comment = Comment(
                id = report.comments.size + 1,
                userId = user.id,
                userName = user.name,
                text = "Status updated to $newStatus: $it",
                timestamp = date,
                isStatusUpdate = true
            )
            report.comments.add(comment)
        }
    }

    fun addComment(reportId: Int, text: String) {
        val report = getReportById(reportId) ?: return
        val user = UserRepository.getCurrentUser() ?: return
        val date = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date())
        
        val comment = Comment(
            id = report.comments.size + 1,
            userId = user.id,
            userName = user.name,
            text = text,
            timestamp = date
        )
        report.comments.add(comment)
    }

    fun clearUserReports(userId: Int) {
        reports.removeAll { it.userId == userId }
    }
}