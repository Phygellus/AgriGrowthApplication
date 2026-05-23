package com.example.agrigrowthapplication.data

data class Shop(
    val name: String,
    val address: String,
    val isOpen: Boolean?,
    val rating: Double?,
    val photoReference: String?
)