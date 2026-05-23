package com.example.agrigrowthapplication.screens.login

import com.example.agrigrowthapplication.app.CustomApp

class LoginModel(private var app: CustomApp) {
    fun loggedin(username: String, password: String): Boolean{
        return (username == app.getUserInfo().username) && (password==app.getUserInfo().password)
    }
}