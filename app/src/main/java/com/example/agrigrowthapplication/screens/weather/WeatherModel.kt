package com.example.agrigrowthapplication.screens.weather

import com.example.agrigrowthapplication.app.CustomApp
import com.example.agrigrowthapplication.data.Weather

class WeatherModel(private var app: CustomApp) {
    fun getCity(): String{
        return app.getUserInfo().location
    }
    fun setWeather(weather: Weather){
        app.setWeather(weather)
    }
}