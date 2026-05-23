package com.example.agrigrowthapplication.screens.register

import com.example.agrigrowthapplication.data.UserInfo
import com.example.agrigrowthapplication.screens.login.LoginActivity
import com.example.agrigrowthapplication.utils.start

class RegisterPresenter (private val view: RegisterContract.View, private val model: RegisterModel): RegisterContract.Presenter{
    override fun registerUser(user: UserInfo) {

        if (
            user.firstname.isEmpty() ||
            user.lastname.isEmpty() ||
            user.username.isEmpty() ||
            user.password.isEmpty() ||
            user.location.isEmpty()
        ) {

            view.showMessage("Please fill all fields")
            return
        }
        model.register(user);
        view.showMessage("Registration Successful")
        view.clearFields()
        view.navigatetoLogin()
    }
}