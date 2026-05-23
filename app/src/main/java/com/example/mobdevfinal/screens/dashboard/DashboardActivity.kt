package com.example.mobdevfinal.screens.dashboard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Report
import com.example.mobdevfinal.utils.setupBottomNav
import com.example.mobdevfinal.utils.toast
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    private lateinit var presenter: DashboardContract.Presenter
    private lateinit var rvReports: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        presenter = DashboardPresenter(this, DashboardModel())
        
        setupBottomNav(R.id.navigation_dashboard)

        rvReports = findViewById(R.id.rv_reports)
        rvReports.layoutManager = LinearLayoutManager(this)

        findViewById<FloatingActionButton>(R.id.fab_add_report).setOnClickListener {
            presenter.onAddReportClicked()
        }
    }

    override fun onResume() {
        super.onResume()
        presenter.start()
    }

    override fun displayReports(reports: List<Report>) {
        rvReports.adapter = ReportAdapter(reports) { report ->
            val intent = android.content.Intent(this, com.example.mobdevfinal.screens.reportdetails.ReportDetailsActivity::class.java)
            intent.putExtra("REPORT_ID", report.id)
            startActivity(intent)
        }
    }

    override fun showMessage(message: String) = toast(message)

    override fun navigateToAddReport() {
        startActivity(android.content.Intent(this, com.example.mobdevfinal.screens.reportform.ReportFormActivity::class.java))
    }
}