package com.example.agrigrowthapplication.screens.profile

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.UserInfo
import com.example.agrigrowthapplication.screens.dashboard.DashboardActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.disable
import com.example.agrigrowthapplication.utils.enable
import com.example.agrigrowthapplication.utils.getButtonView
import com.example.agrigrowthapplication.utils.getEditTextValue
import com.example.agrigrowthapplication.utils.setEditTextText
import com.example.agrigrowthapplication.utils.start

class ProfileActivity: Activity() {
    private lateinit var buttonDashboard: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        buttonDashboard = getButtonView(R.id.buttonDashboard)
        buttonDashboard.setOnClickListener {
            start(DashboardActivity::class.java)
        }
        app().getUserInfo().let {
            setEditTextText(R.id.edittextUsername, "${it.username}")
            setEditTextText(R.id.edittextPassword, "${it.password}")
            setEditTextText(R.id.edittextFirstname, "${it.firstname}")
            setEditTextText(R.id.edittextLastname, "${it.lastname}")
            setEditTextText(R.id.edittextLocation, "${it.location}")
        }
        val buttonEditSave = getButtonView(R.id.buttonEditSave)
        buttonEditSave.setOnClickListener {
            if (buttonEditSave.text.toString().equals("Edit", true)) {
                buttonEditSave.text = "Save"
                enable(R.id.edittextUsername)
                enable(R.id.edittextPassword)
                enable(R.id.edittextFirstname)
                enable(R.id.edittextLastname)
                enable(R.id.edittextLocation)
            } else {
                buttonEditSave.text = "Edit"
                disable(R.id.edittextUsername)
                disable(R.id.edittextPassword)
                disable(R.id.edittextFirstname)
                disable(R.id.edittextLastname)
                disable(R.id.edittextLocation)

                val username = getEditTextValue(R.id.edittextUsername)
                val password = getEditTextValue(R.id.edittextPassword)
                val firstname = getEditTextValue(R.id.edittextFirstname)
                val lastname = getEditTextValue(R.id.edittextLastname)
                val location = getEditTextValue(R.id.edittextLocation)

                if (!username.isNullOrEmpty() && !password.isNullOrEmpty()
                    && !firstname.isNullOrEmpty() && !lastname.isNullOrEmpty()
                ) {
                    val cropList = app().getCrops()
                    app().setUserInfo(
                        UserInfo(
                            username, password, firstname, lastname, location
                        )
                    )

                    app().getUserInfo().crops=cropList

                } else {
                    Toast.makeText(this,"All fields must not be empty!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}