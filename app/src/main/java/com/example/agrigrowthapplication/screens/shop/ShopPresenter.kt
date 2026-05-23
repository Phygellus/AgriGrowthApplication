package com.example.agrigrowthapplication.screens.shop

import android.os.Handler
import android.os.Looper

class ShopPresenter(
    private var view: ShopContract.View?,
    private val model: ShopModel,
    private val repository: ShopRepository
) : ShopContract.Presenter {

    private val mainHandler = Handler(Looper.getMainLooper())

    override fun loadNearbyShops() {
        val city = model.getCity().trim()

        if (city.isBlank()) {
            view?.showMessage("No location found in your profile. Please update your account.")
            return
        }

        mainHandler.post { view?.showLoading(true) }

        repository.fetchShopsInCity(city) { shops ->
            mainHandler.post {
                view?.showLoading(false)
                when {
                    shops == null -> view?.showMessage("Failed to load shops. Check your internet connection.")
                    shops.isEmpty() -> view?.showEmpty()
                    else -> view?.showShops(shops)
                }
            }
        }
    }

    override fun onDestroy() {
        view = null
    }
}