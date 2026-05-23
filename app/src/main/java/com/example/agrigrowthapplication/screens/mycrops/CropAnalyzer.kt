package com.example.agrigrowthapplication.screens.mycrops

import android.graphics.Bitmap
import android.graphics.Color
import androidx.core.graphics.get

class CropAnalyzer {
    fun detectHealth(bitmap: Bitmap): String {

        var greenPixels = 0
        var yellowPixels = 0
        var brownPixels = 0

        for (x in 0 until bitmap.width step 10) {
            for (y in 0 until bitmap.height step 10) {

                val pixel = bitmap[x, y]

                val r = Color.red(pixel)
                val g = Color.green(pixel)
                val b = Color.blue(pixel)

                // GREEN
                if (g > r && g > b) {
                    greenPixels++
                }

                // YELLOW
                else if (r > 150 && g > 150) {
                    yellowPixels++
                }

                // BROWN
                else if (r > 100 && g < 100) {
                    brownPixels++
                }
            }
        }

        return when {

            greenPixels > yellowPixels &&
                    greenPixels > brownPixels -> {
                "Healthy"
            }

            yellowPixels > brownPixels -> {
                "Needs Water"
            }

            else -> {
                "Diseased"
            }
        }
    }
}