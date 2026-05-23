package com.example.mobdevfinal.screens.reportdetails

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Report

class ReportDetailsActivity : AppCompatActivity(), ReportDetailsContract.View {

    private lateinit var presenter: ReportDetailsContract.Presenter
    private var reportId: Int = -1

    private lateinit var ivImage: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvStatus: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvDescription: TextView
    private lateinit var rvComments: RecyclerView
    private lateinit var etComment: EditText
    private lateinit var btnSendComment: ImageButton
    private lateinit var adminSection: View
    private lateinit var spStatus: Spinner
    private lateinit var btnUpdateStatus: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report_details)

        reportId = intent.getIntExtra("REPORT_ID", -1)
        presenter = ReportDetailsPresenter(this)

        initViews()
        setupSpinner()

        presenter.start(reportId)
    }

    private fun initViews() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        ivImage = findViewById(R.id.iv_details_image)
        tvTitle = findViewById(R.id.tv_details_title)
        tvStatus = findViewById(R.id.tv_details_status)
        tvLocation = findViewById(R.id.tv_details_location)
        tvDate = findViewById(R.id.tv_details_date)
        tvDescription = findViewById(R.id.tv_details_description)
        rvComments = findViewById(R.id.rv_comments)
        etComment = findViewById(R.id.et_comment)
        btnSendComment = findViewById(R.id.btn_send_comment)
        adminSection = findViewById(R.id.admin_section)
        spStatus = findViewById(R.id.sp_status)
        btnUpdateStatus = findViewById(R.id.btn_update_status)

        rvComments.layoutManager = LinearLayoutManager(this)

        btnSendComment.setOnClickListener {
            presenter.addComment(reportId, etComment.text.toString())
        }

        btnUpdateStatus.setOnClickListener {
            val newStatus = spStatus.selectedItem.toString()
            presenter.updateStatus(reportId, newStatus, etComment.text.toString())
        }
    }

    private fun setupSpinner() {
        val statuses = arrayOf("Pending", "Under Review", "In Progress", "Resolved")
        val adapter = ArrayAdapter(this, R.layout.spinner_item, statuses)
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spStatus.adapter = adapter
    }

    override fun displayReport(report: Report) {
        tvTitle.text = report.title
        tvLocation.text = report.location
        tvDate.text = "Posted on ${report.datePosted}"
        tvDescription.text = report.description
        tvStatus.text = report.status.uppercase()

        val statusColor = when (report.status) {
            "Pending" -> "#D92243"
            "Under Review" -> "#F69D39"
            "In Progress" -> "#1A73E8"
            "Resolved" -> "#2E7D32"
            else -> "#757575"
        }
        tvStatus.background.setTint(Color.parseColor(statusColor))

        Glide.with(this)
            .load(report.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .into(ivImage)

        rvComments.adapter = CommentAdapter(report.comments)
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun clearCommentInput() {
        etComment.setText("")
    }

    override fun showAdminControls(visible: Boolean) {
        adminSection.visibility = if (visible) View.VISIBLE else View.GONE
    }
}