package com.example.agrigrowthapplication.screens.shop

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.example.agrigrowthapplication.BuildConfig
import com.example.agrigrowthapplication.data.Shop

class ShopRepository(private val context: Context) {

    companion object {
        private const val QUERY_PREFIX = "agricultural supply farm garden shop in"
    }
    fun fetchShopsInCity(
        city: String,
        callback: (List<Shop>?) -> Unit
    ) {
        val apiKey = BuildConfig.PLACES_API_KEY
        val query = "$QUERY_PREFIX $city"
        val url = "https://maps.googleapis.com/maps/api/place/textsearch/json" +
                "?query=$query" +
                "&key=$apiKey"
        val request = JsonObjectRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    val status = response.optString("status")
                    if (status != "OK" && status != "ZERO_RESULTS") {
                        println("Places API status: $status — ${response.optString("error_message")}")
                        callback(null)
                        return@JsonObjectRequest
                    }
                    val results = response.getJSONArray("results")
                    val shops = mutableListOf<Shop>()

                    for (i in 0 until results.length()) {
                        val place = results.getJSONObject(i)

                        val name = place.optString("name", "Unknown Shop")
                        val address = place.optString("formatted_address", "Address unavailable")
                        val isOpen = if (place.has("opening_hours")) {
                            place.getJSONObject("opening_hours").optBoolean("open_now")
                        } else null
                        val rating = if (place.has("rating")) place.getDouble("rating") else null
                        val photoRef = if (place.has("photos")) {
                            place.getJSONArray("photos")
                                .getJSONObject(0)
                                .optString("photo_reference")
                                .ifEmpty { null }
                        } else null
                        shops.add(Shop(name, address, isOpen, rating, photoRef))
                    }
                    callback(shops)
                } catch (e: Exception) {
                    e.printStackTrace()
                    callback(null)
                }
            },
            { error ->
                val statusCode = error.networkResponse?.statusCode
                val body = error.networkResponse?.data?.toString(Charsets.UTF_8)
                println("Places API error $statusCode: $body")
                callback(null)
            }
        )

        VolleyShopSingleton.getQueue(context).add(request)
    }
    fun buildPhotoUrl(photoReference: String, maxWidth: Int = 400): String {
        val apiKey = BuildConfig.PLACES_API_KEY
        return "https://maps.googleapis.com/maps/api/place/photo" +
                "?maxwidth=$maxWidth" +
                "&photoreference=$photoReference" +
                "&key=$apiKey"
    }
}
object VolleyShopSingleton {
    private var queue: com.android.volley.RequestQueue? = null
    fun getQueue(context: Context): com.android.volley.RequestQueue {
        if (queue == null) queue = com.android.volley.toolbox.Volley
            .newRequestQueue(context.applicationContext)
        return queue!!
    }
}
