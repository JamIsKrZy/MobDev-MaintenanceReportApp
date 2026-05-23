package com.example.mobdevfinal.screens.myposts

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Report
import com.example.mobdevfinal.screens.dashboard.ReportAdapter
import com.example.mobdevfinal.utils.setupBottomNav
import com.example.mobdevfinal.utils.toast

class MyPostsActivity : AppCompatActivity(), MyPostsContract.View {

    private lateinit var presenter: MyPostsContract.Presenter
    private lateinit var rvMyReports: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_posts)

        presenter = MyPostsPresenter(this, MyPostsModel())

        setupBottomNav(R.id.navigation_my_posts)

        rvMyReports = findViewById(R.id.rv_my_reports)
        rvMyReports.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        presenter.start()
    }

    override fun displayUserReports(reports: List<Report>) {
        rvMyReports.adapter = ReportAdapter(reports) { report ->
            val intent = android.content.Intent(this, com.example.mobdevfinal.screens.reportdetails.ReportDetailsActivity::class.java)
            intent.putExtra("REPORT_ID", report.id)
            startActivity(intent)
        }
    }

    override fun showMessage(message: String) = toast(message)

    override fun showEmptyState() {
        toast("You haven't posted any reports yet.")
    }

    override fun navigateToEditReport(reportId: Int) {
        val intent = android.content.Intent(this, com.example.mobdevfinal.screens.reportform.ReportFormActivity::class.java)
        intent.putExtra("REPORT_ID", reportId)
        startActivity(intent)
    }
}