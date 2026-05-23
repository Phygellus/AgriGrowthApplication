package com.example.agrigrowthapplication.screens.login

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.screens.dashboard.DashboardActivity
import com.example.agrigrowthapplication.screens.register.RegisterActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start

class LoginActivity: Activity(), LoginContract.View {

    private lateinit var etxtUsername: EditText
    private lateinit var etxtPassword: EditText

    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button

    private lateinit var presenter: LoginPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etxtUsername =
            findViewById(R.id.etxtUsername)

        etxtPassword =
            findViewById(R.id.etxtPassword)

        btnLogin =
            findViewById(R.id.btnLogin)
        btnRegister=findViewById(R.id.btnRegister)
        presenter = LoginPresenter(this, LoginModel(app()))

        btnLogin.setOnClickListener {

            val email =
                etxtUsername.text.toString()
            val password =
                etxtPassword.text.toString()
            presenter.login(
                email,
                password
            )
        }
        btnRegister.setOnClickListener {navigateToRegister()}
    }

    override fun displayMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun clearFields() {
        etxtUsername.text.clear()
        etxtPassword.text.clear()
    }

    override fun navigateToDashboard() {
        start(DashboardActivity::class.java)
    }

    override fun navigateToRegister() {
        start(RegisterActivity::class.java)
    }

}