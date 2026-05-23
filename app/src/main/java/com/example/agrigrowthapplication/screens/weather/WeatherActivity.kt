package com.example.agrigrowthapplication.screens.weather

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Weather
import com.example.agrigrowthapplication.screens.dashboard.DashboardActivity
import com.example.agrigrowthapplication.screens.mycrops.CropActivity
import com.example.agrigrowthapplication.screens.profile.ProfileActivity
import com.example.agrigrowthapplication.screens.shop.ShopActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start

class WeatherActivity: Activity(), WeatherContract.View {
    private lateinit var txtWeather: TextView
    private lateinit var btnProfile: ImageButton
    private lateinit var btnDashboard: Button
    private lateinit var btnCrops: Button
    private lateinit var btnShop: Button

    private lateinit var presenter: WeatherPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_weather)

        txtWeather =
            findViewById(R.id.txtWeather)
        btnProfile =
            findViewById(R.id.btnProfile)

        btnCrops =
            findViewById(R.id.btnCrops)

        btnDashboard =
            findViewById(R.id.btnDashboard)

        btnShop =
            findViewById(R.id.btnShop)
        btnProfile.setOnClickListener {navigateToProf()}

        btnCrops.setOnClickListener {navigateToMyCrops()}

        btnDashboard.setOnClickListener {navigateToDashboard()}

        btnShop.setOnClickListener {navigateToShop()}

        presenter =
            WeatherPresenter(this, this, WeatherModel(app()))

        presenter.getWeather()
    }

    @SuppressLint("SetTextI18n")
    override fun showWeather(weather: Weather) {

        txtWeather.text =
            """
            City: ${weather.city}
            Temperature: ${weather.temperature}°C
            Humidity: ${weather.humidity}%
            Condition: ${weather.condition}
            """.trimIndent()
    }

    override fun showMessage(message: String) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun setText(message: String) {
        txtWeather.text=message
    }

    override fun navigateToMyCrops() {
        start(CropActivity::class.java)
    }

    override fun navigateToDashboard() {
        start(DashboardActivity::class.java)
    }

    override fun navigateToShop() {
        start(ShopActivity::class.java)
    }

    override fun navigateToProf() {
        start(ProfileActivity::class.java)
    }
}