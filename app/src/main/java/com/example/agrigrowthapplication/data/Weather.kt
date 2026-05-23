package com.example.agrigrowthapplication.data

data class Weather(
    var temperature: Double,
    var humidity: Int,
    var condition: String,
    var city: String
)