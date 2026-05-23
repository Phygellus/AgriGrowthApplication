package com.example.agrigrowthapplication.app

import android.app.Application
import android.util.Log
import com.example.agrigrowthapplication.data.Crop
import com.example.agrigrowthapplication.data.UserInfo
import com.example.agrigrowthapplication.data.Weather

class CustomApp : Application() {
    private var user= UserInfo()
    override fun onCreate() {
        super.onCreate()
        Log.e("CustomApp", "CustomApp:onCreate() is called")
    }
    fun getUserInfo()=this.user
    fun setUserInfo(userInfo: UserInfo){
        this.user=userInfo
    }
    fun getCrops(): ArrayList<Crop> {
        return user.crops
    }
    fun addCrop(crop: Crop){
        user.crops.add(crop)
    }
    fun removeCrop(position: Int){
        user.crops.removeAt(position)
    }
    fun setWeather(weather: Weather){user.weather=weather}
    fun clearInfo(){
        this.user.weather.city=""
        this.user.weather.condition=""
        this.user.weather.humidity=0
        this.user.weather.temperature=0.00
        this.user.crops.clear()
        this.user.username=""
        this.user.password=""
        this.user.firstname=""
        this.user.lastname=""
        this.user.location=""
    }
}