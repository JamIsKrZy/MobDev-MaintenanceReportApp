package com.example.mobdevfinal.screens.dashboard

import com.example.mobdevfinal.data.models.Report

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val model: DashboardModel
) : DashboardContract.Presenter {

    override fun start() {
        val reports = model.fetchAllReports()
        view.displayReports(reports)
    }

    override fun onAddReportClicked() {
        view.navigateToAddReport()
    }

    override fun onReportClicked(report: Report) {
        view.showMessage("Viewing: ${report.title}")
    }
}