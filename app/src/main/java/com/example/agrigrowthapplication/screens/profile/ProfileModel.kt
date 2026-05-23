package com.example.agrigrowthapplication.screens.profile

import com.example.agrigrowthapplication.app.CustomApp
import com.example.agrigrowthapplication.data.UserInfo

class ProfileModel(private var app: CustomApp){
    fun getUserInfo(): UserInfo{
        return app.getUserInfo()
    }
}