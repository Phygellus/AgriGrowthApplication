package com.example.agrigrowthapplication.data

data class UserInfo (
    var username: String = "",
    var password: String = "",
    var firstname: String = "",
    var lastname : String = "",
    var location : String = ""
){
    var crops = ArrayList<Crop>()
    lateinit var weather: Weather
}