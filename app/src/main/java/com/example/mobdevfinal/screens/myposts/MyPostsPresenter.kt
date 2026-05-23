package com.example.mobdevfinal.screens.myposts

import com.example.mobdevfinal.data.models.Report

class MyPostsPresenter(
    private val view: MyPostsContract.View,
    private val model: MyPostsModel
) : MyPostsContract.Presenter {

    override fun start() {
        val reports = model.fetchUserReports()
        if (reports.isEmpty()) {
            view.showEmptyState()
        } else {
            view.displayUserReports(reports)
        }
    }

    override fun onReportClicked(report: Report) {
        view.navigateToEditReport(report.id)
    }
}