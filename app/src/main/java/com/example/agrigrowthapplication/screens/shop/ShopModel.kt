package com.example.agrigrowthapplication.screens.shop

import com.example.agrigrowthapplication.app.CustomApp

class ShopModel(private val app: CustomApp) {
    fun getCity(): String = app.getUserInfo().location
}