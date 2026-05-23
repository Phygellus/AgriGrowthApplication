package com.example.agrigrowthapplication.screens.register

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.UserInfo
import com.example.agrigrowthapplication.screens.login.LoginActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start

class RegisterActivity :
    Activity(),
    RegisterContract.View {

    private lateinit var etxtFirstName: EditText
    private lateinit var etxtLastName: EditText
    private lateinit var etxtUsername: EditText
    private lateinit var etxtPassword: EditText
    private lateinit var etxtLocation: EditText

    private lateinit var btnRegister: Button

    private lateinit var presenter: RegisterPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        etxtFirstName =
            findViewById(R.id.etxtFirstName)

        etxtLastName =
            findViewById(R.id.etxtLastName)

        etxtUsername =
            findViewById(R.id.etxtUsername)

        etxtPassword =
            findViewById(R.id.etxtPassword)

        etxtLocation =
            findViewById(R.id.etxtLocation)

        btnRegister =
            findViewById(R.id.btnRegister)

        presenter = RegisterPresenter(this, RegisterModel(app()))

        btnRegister.setOnClickListener {

            val user = UserInfo(

                etxtUsername.text.toString(),
                etxtPassword.text.toString(),
                etxtFirstName.text.toString(),
                etxtLastName.text.toString(),
                etxtLocation.text.toString()
            )

            presenter.registerUser(user)
        }
    }

    override fun showMessage(message: String) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun clearFields() {

        etxtFirstName.text.clear()
        etxtLastName.text.clear()
        etxtUsername.text.clear()
        etxtPassword.text.clear()
        etxtLocation.text.clear()
    }

    override fun navigatetoLogin() {
        start(LoginActivity::class.java)
    }
}