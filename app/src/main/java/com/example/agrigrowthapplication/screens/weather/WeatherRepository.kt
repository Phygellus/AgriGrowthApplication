package com.example.agrigrowthapplication.screens.weather

import android.content.Context
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.agrigrowthapplication.BuildConfig
import com.example.agrigrowthapplication.data.Weather
class WeatherRepository(
    private val context: Context
) {

    fun fetchWeather(
        city: String,
        callback: (Weather?) -> Unit
    ) {
        val apiKey = BuildConfig.WEATHER_API_KEY
        val url =
            "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$apiKey&units=metric"
        val queue = VolleySingleton.getQueue(context)
        val request = JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                val main = response.getJSONObject("main")
                val weatherArray = response.getJSONArray("weather")
                val weatherObject = weatherArray.getJSONObject(0)
                val weather = Weather(
                    main.getDouble("temp"),
                    main.getInt("humidity"),
                    weatherObject.getString("main"),
                    city
                )
                callback(weather)
            },
            { error ->
                val statusCode = error.networkResponse?.statusCode
                val body = error.networkResponse?.data?.toString(Charsets.UTF_8)
                println("Error $statusCode: $body")
                callback(null)
            }
        )
        queue.add(request)
    }
}

object VolleySingleton {
    private var requestQueue: RequestQueue? = null

    fun getQueue(context: Context): RequestQueue {
        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(context.applicationContext)
        }
        return requestQueue!!
    }
}
