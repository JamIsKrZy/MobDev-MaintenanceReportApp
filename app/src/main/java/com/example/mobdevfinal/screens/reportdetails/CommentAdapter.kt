package com.example.mobdevfinal.screens.reportdetails

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.Comment

class CommentAdapter(private val comments: List<Comment>) : RecyclerView.Adapter<CommentAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val userName: TextView = view.findViewById(R.id.tv_comment_user)
        val date: TextView = view.findViewById(R.id.tv_comment_date)
        val text: TextView = view.findViewById(R.id.tv_comment_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_comment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val comment = comments[position]
        holder.userName.text = comment.userName
        holder.date.text = comment.timestamp
        holder.text.text = comment.text
        
        if (comment.isStatusUpdate) {
            holder.text.setTypeface(null, Typeface.BOLD_ITALIC)
        } else {
            holder.text.setTypeface(null, Typeface.NORMAL)
        }
    }

    override fun getItemCount() = comments.size
}