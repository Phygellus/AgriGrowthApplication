package com.example.agrigrowthapplication.screens.dashboard

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageButton
import android.widget.ListView
import android.widget.TextView
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Crop
import com.example.agrigrowthapplication.screens.login.LoginActivity
import com.example.agrigrowthapplication.screens.mycrops.CropActivity
import com.example.agrigrowthapplication.screens.profile.ProfileActivity
import com.example.agrigrowthapplication.screens.shop.ShopActivity
import com.example.agrigrowthapplication.screens.weather.WeatherActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start

class DashboardActivity : Activity(), DashboardContract.View {

    private lateinit var txtWelcome: TextView
    private lateinit var listView: ListView
    private lateinit var btnProfile: ImageButton
    private lateinit var btnCrops: Button
    private lateinit var btnWeather: Button
    private lateinit var btnShop: Button
    private lateinit var btnLogout: ImageButton
    private lateinit var presenter: DashboardPresenter

    private val cropStrings = ArrayList<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        txtWelcome  = findViewById(R.id.txtWelcome)
        listView    = findViewById(R.id.dbcropList)
        btnProfile  = findViewById(R.id.btnProfile)
        btnCrops    = findViewById(R.id.btnCrops)
        btnWeather  = findViewById(R.id.btnWeather)
        btnShop     = findViewById(R.id.btnShop)
        btnLogout   = findViewById(R.id.btnLogout)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, cropStrings)
        listView.adapter = adapter

        btnProfile.setOnClickListener { navigateToProf() }
        btnCrops.setOnClickListener   { navigateToMyCrops() }
        btnWeather.setOnClickListener { navigateToWeather() }
        btnShop.setOnClickListener    { navigateToShop() }
        btnLogout.setOnClickListener  { navigateToLogin() }

        presenter = DashboardPresenter(this, DashboardModel(app()))
        presenter.loadCrop()
    }

    override fun displayUser(message: String) {
        txtWelcome.text = message
    }

    override fun displayCrops(crops: ArrayList<Crop>) {
        cropStrings.clear()
        crops.forEach { cropStrings.add(it.toString()) }
        adapter.notifyDataSetChanged()
    }

    override fun navigateToMyCrops() { start(CropActivity::class.java) }
    override fun navigateToWeather() { start(WeatherActivity::class.java) }
    override fun navigateToShop()    { start(ShopActivity::class.java) }
    override fun navigateToProf()    { start(ProfileActivity::class.java) }
    override fun navigateToLogin()   {
        presenter.logout()
        start(LoginActivity::class.java)
    }
}
