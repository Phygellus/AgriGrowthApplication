package com.example.agrigrowthapplication.screens.mycrops

import android.graphics.Bitmap
import com.example.agrigrowthapplication.data.Crop

class CropPresenter (private val view: CropContract.View, private val model: CropModel): CropContract.Presenter {
    private val cropList = model.getCrops()

    private val analyzer = CropAnalyzer()

    override fun loadCrops() {

        view.showCrops(cropList)
    }

    override fun addCrop(crop: Crop) {

        model.addCrop(crop)

        view.showCrops(cropList)

        view.showMessage("Crop Added")
    }

    override fun removeCrop(position: Int) {

        model.removeCrop(position)

        view.showCrops(cropList)

        view.showMessage("Crop Removed")
    }

    override fun scanCropImage(bitmap: Bitmap): String {
        return analyzer.detectHealth(bitmap)
    }
}