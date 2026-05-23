package com.example.mobdevfinal.utils

import android.app.Activity
import android.content.Intent
import android.widget.Toast
import com.example.mobdevfinal.R
import com.example.mobdevfinal.screens.dashboard.DashboardActivity
import com.example.mobdevfinal.screens.myposts.MyPostsActivity
import com.example.mobdevfinal.screens.profile.ProfileActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

fun Activity.toast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

fun Activity.setupBottomNav(currentTabId: Int) {
    val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation) ?: return
    
    bottomNav.selectedItemId = currentTabId
    
    bottomNav.setOnItemSelectedListener { item ->
        when (item.itemId) {
            R.id.navigation_dashboard -> {
                if (currentTabId != R.id.navigation_dashboard) {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                }
                true
            }
            R.id.navigation_my_posts -> {
                if (currentTabId != R.id.navigation_my_posts) {
                    startActivity(Intent(this, MyPostsActivity::class.java))
                    finish()
                }
                true
            }
            R.id.navigation_profile -> {
                if (currentTabId != R.id.navigation_profile) {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                }
                true
            }
            else -> false
        }
    }
}