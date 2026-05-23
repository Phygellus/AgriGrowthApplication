package com.example.agrigrowthapplication.utils

import android.app.Activity
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.agrigrowthapplication.app.CustomApp

fun Activity.app(): CustomApp=application as CustomApp
fun Activity.start(toClass: Class <*> ?) {
    startActivity(Intent(this, toClass))
}
fun Activity.setEditTextText(id: Int, string: String) {
    findViewById<EditText>(id).setText("$string")
}

fun Activity.enable(id: Int) {
    (findViewById<View>(id)).isEnabled = true
}

fun Activity.disable(id: Int) {
    (findViewById<View>(id)).isEnabled = false
}
fun Activity.getButtonView(id: Int) = findViewById<Button>(id)
fun Activity.getEditTextValue(id: Int) = findViewById<EditText>(id).text.toString()