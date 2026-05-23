package com.example.agrigrowthapplication.screens.shop

import com.example.agrigrowthapplication.data.Shop

interface ShopContract {

    interface View {
        fun showShops(shops: List<Shop>)
        fun showLoading(isLoading: Boolean)
        fun showMessage(message: String)
        fun showEmpty()
        fun navigateToMyCrops()
        fun navigateToWeather()
        fun navigateToDashboard()
        fun navigateToProf()
    }

    interface Presenter {
        fun loadNearbyShops()
        fun onDestroy()
    }
}
