package com.example.agrigrowthapplication.screens.login

import com.example.agrigrowthapplication.screens.register.RegisterContract
import com.example.agrigrowthapplication.screens.register.RegisterModel

class LoginPresenter(private val view: LoginContract.View, private val model: LoginModel): LoginContract.Presenter {
    var is_loggedin: Boolean = false
    override fun login(username: String, password: String) {
        if(is_loggedin){
            return
        }
        if(model.loggedin(username,password)){
            view.displayMessage("Login Successful!")
            view.navigateToDashboard()
        }else{
            view.displayMessage("Login Failed")
        }
        view.clearFields()
    }
}