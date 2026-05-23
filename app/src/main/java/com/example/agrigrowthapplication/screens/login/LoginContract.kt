package com.example.agrigrowthapplication.screens.login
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