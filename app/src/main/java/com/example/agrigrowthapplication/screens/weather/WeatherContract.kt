package com.example.agrigrowthapplication.screens.weather

import com.example.agrigrowthapplication.data.Weather

interface WeatherContract {
    interface View {
        fun showWeather(weather: Weather)
        fun showMessage(message: String)
        fun setText(message: String)
        fun navigateToMyCrops()
        fun navigateToDashboard()
        fun navigateToShop()
        fun navigateToProf()
    }
    interface Presenter {
        fun getWeather()
    }
}