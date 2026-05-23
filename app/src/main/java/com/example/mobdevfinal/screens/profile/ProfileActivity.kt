package com.example.mobdevfinal.screens.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.mobdevfinal.R
import com.example.mobdevfinal.data.models.User
import com.example.mobdevfinal.screens.login.LoginActivity
import com.example.mobdevfinal.utils.setupBottomNav
import com.example.mobdevfinal.utils.toast

class ProfileActivity : AppCompatActivity(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        presenter = ProfilePresenter(this, ProfileModel())

        setupBottomNav(R.id.navigation_profile)

        findViewById<Button>(R.id.btn_reset_password).setOnClickListener {
            presenter.onResetPasswordClicked()
        }

        findViewById<Button>(R.id.btn_clear_posts).setOnClickListener {
            presenter.onClearPostsClicked()
        }

        findViewById<Button>(R.id.btn_logout).setOnClickListener {
            presenter.onLogoutClicked()
        }

        presenter.start()
    }

    override fun displayUserProfile(user: User) {
        findViewById<TextView>(R.id.tv_profile_name).text = user.name
        findViewById<TextView>(R.id.tv_profile_email).text = user.email
    }

    override fun showMessage(message: String) = toast(message)

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun navigateToChangePassword() {
        startActivity(Intent(this, com.example.mobdevfinal.screens.changepassword.ChangePasswordActivity::class.java))
    }

    override fun showClearPostsConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Clear All Posts")
            .setMessage("Are you sure you want to delete all your maintenance reports? This action cannot be undone.")
            .setPositiveButton("Clear") { _, _ -> presenter.confirmClearPosts() }
            .setNegativeButton("Cancel", null)
            .show()
    }
}