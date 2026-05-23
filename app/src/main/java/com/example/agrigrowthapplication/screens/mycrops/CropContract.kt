package com.example.agrigrowthapplication.screens.mycrops

import android.graphics.Bitmap
import com.example.agrigrowthapplication.data.Crop

interface CropContract {

    interface View {

        fun showCrops(crops: ArrayList<Crop>)

        fun showMessage(message: String)
        fun navigateToDashboard()
        fun navigateToWeather()
        fun navigateToShop()
        fun navigateToProf()
    }

    interface Presenter {

        fun loadCrops()

        fun addCrop(crop: Crop)

        fun removeCrop(position: Int)

        fun scanCropImage(bitmap: Bitmap): String
    }
}