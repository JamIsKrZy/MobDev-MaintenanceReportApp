package com.example.mobdevfinal.screens.reportform

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.bumptech.glide.Glide
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Report

class ReportFormActivity : AppCompatActivity(), ReportFormContract.View {

    private lateinit var presenter: ReportFormContract.Presenter
    private lateinit var etTitle: EditText
    private lateinit var etLocation: EditText
    private lateinit var etDescription: EditText
    private lateinit var ivSelectedImage: ImageView
    private lateinit var btnSelectImage: Button
    private lateinit var btnSubmit: Button
    private lateinit var toolbar: Toolbar
    private var reportId: Int = -1
    private var selectedImageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            Glide.with(this).load(it).into(ivSelectedImage)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report_form)

        presenter = ReportFormPresenter(this)
        
        toolbar = findViewById(R.id.toolbar)
        etTitle = findViewById(R.id.et_title)
        etLocation = findViewById(R.id.et_location)
        etDescription = findViewById(R.id.et_description)
        ivSelectedImage = findViewById(R.id.iv_selected_image)
        btnSelectImage = findViewById(R.id.btn_select_image)
        btnSubmit = findViewById(R.id.btn_submit)

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        btnSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        reportId = intent.getIntExtra("REPORT_ID", -1)
        if (reportId != -1) {
            toolbar.title = "Edit Report"
            btnSubmit.text = "Update Report"
            presenter.loadReport(reportId)
        }

        btnSubmit.setOnClickListener {
            val title = etTitle.text.toString()
            val location = etLocation.text.toString()
            val description = etDescription.text.toString()
            
            if (title.isBlank() || location.isBlank() || description.isBlank()) {
                showError("Please fill in all required fields")
                return@setOnClickListener
            }

            presenter.saveReport(
                reportId,
                title,
                location,
                description,
                selectedImageUri?.toString()
            )
        }
    }

    override fun showReportData(report: Report) {
        etTitle.setText(report.title)
        etLocation.setText(report.location)
        etDescription.setText(report.description)
        report.imageUrl?.let {
            selectedImageUri = Uri.parse(it)
            Glide.with(this).load(selectedImageUri).into(ivSelectedImage)
        }
    }

    override fun showSuccess(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun finishActivity() {
        finish()
    }
}