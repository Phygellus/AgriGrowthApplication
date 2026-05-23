package com.example.agrigrowthapplication.screens.dashboard

import com.example.agrigrowthapplication.data.Crop

interface DashboardContract {
    interface View{
        fun displayUser(message: String)
        fun displayCrops(cropList: ArrayList<Crop>)
        fun navigateToMyCrops()
        fun navigateToWeather()
        fun navigateToShop()
        fun navigateToProf()
        fun navigateToLogin()
    }
    interface Presenter{
        fun loadCrop()
        fun logout()

    }
}