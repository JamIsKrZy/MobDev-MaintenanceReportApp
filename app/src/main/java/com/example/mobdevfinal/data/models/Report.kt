package com.example.mobdevfinal.data.models

data class Report(
    val id: Int,
    val title: String,
    val description: String,
    val location: String,
    val datePosted: String,
    val imageUrl: String? = null,
    val userId: Int,
    var status: String = "Pending", // Pending, Under Review, In Progress, Resolved
    val comments: MutableList<Comment> = mutableListOf()
)

data class Comment(
    val id: Int,
    val userId: Int,
    val userName: String,
    val text: String,
    val timestamp: String,
    val isStatusUpdate: Boolean = false
)