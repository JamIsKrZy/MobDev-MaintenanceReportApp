package com.example.mobdevfinal.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobdevfinal.R
import com.example.mobdevfinal.screens.dashboard.DashboardActivity
import com.example.mobdevfinal.utils.toast

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        presenter = LoginPresenter(this, LoginModel())

        val etUsername = findViewById<EditText>(R.id.et_username)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val btnLogin = findViewById<Button>(R.id.btn_login)
        val tvRegister = findViewById<TextView>(R.id.tv_register)

        btnLogin.setOnClickListener {
            presenter.onLoginClicked(
                etUsername.text.toString(),
                etPassword.text.toString()
            )
        }

        tvRegister.setOnClickListener {
            presenter.onRegisterClicked()
        }
    }

    override fun showLoading() {
        // Implementation for loading state
    }

    override fun hideLoading() {
        // Implementation for hidden loading state
    }

    override fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun navigateToRegister() {
        startActivity(Intent(this, com.example.mobdevfinal.screens.register.RegisterActivity::class.java))
    }

    override fun showErrorMessage(message: String) = toast(message)
}