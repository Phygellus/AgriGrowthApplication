package com.example.agrigrowthapplication.screens.dashboard

import com.example.agrigrowthapplication.app.CustomApp
import com.example.agrigrowthapplication.data.UserInfo

class DashboardModel(private var app: CustomApp) {
    fun getUser(): UserInfo{
        return app.getUserInfo()
    }
    fun clearInfo(){
        app.clearInfo()
    }
}