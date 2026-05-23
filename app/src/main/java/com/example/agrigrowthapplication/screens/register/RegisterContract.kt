package com.example.agrigrowthapplication.screens.register

import com.example.agrigrowthapplication.data.UserInfo

interface RegisterContract {

    interface View {

        fun showMessage(message: String)
        fun clearFields()
        fun navigatetoLogin()
    }

    interface Presenter {

        fun registerUser(user: UserInfo)
    }
}