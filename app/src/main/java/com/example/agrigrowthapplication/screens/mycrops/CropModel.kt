package com.example.agrigrowthapplication.screens.mycrops

import com.example.agrigrowthapplication.app.CustomApp
import com.example.agrigrowthapplication.data.Crop

class CropModel (private var app: CustomApp) {
    fun getCrops(): ArrayList<Crop> = app.getCrops()
    fun addCrop(crop: Crop){
        app.addCrop(crop)
    }
    fun removeCrop(position: Int){
        app.removeCrop(position)
    }
}