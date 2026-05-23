package com.example.agrigrowthapplication.screens.register

import com.example.agrigrowthapplication.app.CustomApp
import com.example.agrigrowthapplication.data.UserInfo

class RegisterModel(private val app: CustomApp) {
    fun register(userInfo: UserInfo){
        app.setUserInfo(userInfo)
    }

}