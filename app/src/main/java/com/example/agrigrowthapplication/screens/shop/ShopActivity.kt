package com.example.agrigrowthapplication.screens.shop

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Shop
import com.example.agrigrowthapplication.screens.dashboard.DashboardActivity
import com.example.agrigrowthapplication.screens.mycrops.CropActivity
import com.example.agrigrowthapplication.screens.profile.ProfileActivity
import com.example.agrigrowthapplication.screens.weather.WeatherActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start

class ShopActivity : Activity(), ShopContract.View {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var txtEmpty: TextView
    private lateinit var txtCity: TextView
    private lateinit var btnProfile: ImageButton
    private lateinit var btnDashboard: Button
    private lateinit var btnWeather: Button
    private lateinit var btnCrops: Button

    private lateinit var presenter: ShopPresenter
    private val shopList = mutableListOf<Shop>()
    private lateinit var adapter: ShopAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)

        recyclerView = findViewById(R.id.recyclerViewShops)
        progressBar = findViewById(R.id.progressBarShop)
        txtEmpty = findViewById(R.id.txtShopEmpty)
        txtCity = findViewById(R.id.txtShopCity)
        btnProfile =
            findViewById(R.id.btnProfile)

        btnCrops =
            findViewById(R.id.btnCrops)

        btnWeather =
            findViewById(R.id.btnWeather)

        btnDashboard =
            findViewById(R.id.btnDashboard)
        btnProfile.setOnClickListener {navigateToProf()}

        btnCrops.setOnClickListener {navigateToMyCrops()}

        btnWeather.setOnClickListener {navigateToWeather()}

        btnDashboard.setOnClickListener {navigateToDashboard()}

        val model = ShopModel(app())
        val repository = ShopRepository(applicationContext)

        // Show the registered city in the header
        val city = model.getCity()
        txtCity.text = if (city.isNotBlank()) "Shops near $city" else "Nearby Shops"

        presenter = ShopPresenter(this, model, repository)

        adapter = ShopAdapter(shopList) { photoRef ->
            repository.buildPhotoUrl(photoRef)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // No Intent extra, no GPS — city comes straight from the logged-in user
        presenter.loadNearbyShops()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }

    override fun showShops(shops: List<Shop>) {
        txtEmpty.visibility = View.GONE
        recyclerView.visibility = View.VISIBLE
        shopList.clear()
        shopList.addAll(shops)
        adapter.notifyDataSetChanged()
    }

    override fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        if (isLoading) recyclerView.visibility = View.GONE
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    override fun showEmpty() {
        recyclerView.visibility = View.GONE
        txtEmpty.visibility = View.VISIBLE
        txtEmpty.text = "No agricultural shops found in this area."
    }

    override fun navigateToMyCrops() {
        start(CropActivity::class.java)
    }

    override fun navigateToWeather() {
        start(WeatherActivity::class.java)
    }

    override fun navigateToDashboard() {
        start(DashboardActivity::class.java)
    }

    override fun navigateToProf() {
        start(ProfileActivity::class.java)
    }
}