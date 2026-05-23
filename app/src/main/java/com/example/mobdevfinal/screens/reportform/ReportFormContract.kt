package com.example.mobdevfinal.screens.reportform

import com.example.mobdevfinal.data.models.Report

interface ReportFormContract {
    interface View {
        fun showReportData(report: Report)
        fun showSuccess(message: String)
        fun showError(message: String)
        fun finishActivity()
    }

    interface Presenter {
        fun loadReport(reportId: Int)
        fun saveReport(id: Int, title: String, location: String, description: String, imageUrl: String?)
    }
}