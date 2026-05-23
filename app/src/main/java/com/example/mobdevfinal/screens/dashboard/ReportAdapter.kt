package com.example.mobdevfinal.screens.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import androidx.recyclerview.widget.RecyclerView
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Report

class ReportAdapter(
    private val reports: List<Report>,
    private val onItemClick: (Report) -> Unit
) : RecyclerView.Adapter<ReportAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_report_title)
        val location: TextView = view.findViewById(R.id.tv_report_location)
        val date: TextView = view.findViewById(R.id.tv_report_date)
        val status: TextView = view.findViewById(R.id.tv_report_status)
        val description: TextView = view.findViewById(R.id.tv_report_description)
        val image: ImageView = view.findViewById(R.id.iv_report_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_report, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val report = reports[position]
        holder.title.text = report.title
        holder.location.text = report.location
        holder.date.text = report.datePosted
        holder.status.text = report.status.uppercase()
        holder.description.text = report.description
        
        // Change status color based on status
        val statusColor = when (report.status) {
            "Pending" -> "#D92243"
            "Under Review" -> "#F69D39"
            "In Progress" -> "#1A73E8"
            "Resolved" -> "#2E7D32"
            else -> "#757575"
        }
        holder.status.background.setTint(android.graphics.Color.parseColor(statusColor))
        
        Glide.with(holder.itemView.context)
            .load(report.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.image)
        
        holder.itemView.setOnClickListener { onItemClick(report) }
    }

    override fun getItemCount() = reports.size
}