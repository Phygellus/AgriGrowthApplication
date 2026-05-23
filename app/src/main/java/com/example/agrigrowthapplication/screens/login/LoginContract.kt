package com.example.agrigrowthapplication.screens.login

import android.os.Message

interface LoginContract {
    interface View{
        fun displayMessage(message: String)
        fun clearFields()
        fun navigateToDashboard()
        fun navigateToRegister()
    }

    interface Presenter{
        fun login(username:String, password:String)
    }
}