package com.example.agrigrowthapplication.screens.weather

import android.content.Context
import android.os.Handler
import android.os.Looper

class WeatherPresenter(private var view: WeatherContract.View,private var context: Context, private var model: WeatherModel): WeatherContract.Presenter {
    private val repository = WeatherRepository(context)
    private val mainHandler = Handler(Looper.getMainLooper())
    override fun getWeather() {
        val city = model.getCity().trim()

        // FIX: Guard against an empty city before firing the network request
        if (city.isEmpty()) {
            view.showMessage("No city configured")
            view.setText("Cannot preview weather :(")
            return
        }

        repository.fetchWeather(city) { weather ->
            mainHandler.post {
                if (weather != null) {
                    view.showWeather(weather)
                    model.setWeather(weather)
                } else {
                    view.showMessage("Weather not found")
                    view.setText("Cannot preview weather :(")
                }
            }
        }
    }
}