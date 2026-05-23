package com.example.agrigrowthapplication.data

data class Crop(
    val name: String,
    var health: String,
    var age: Int
    //var imagePath: String? = null
){
    override fun toString(): String {
        return "$name | $age days \nHealth: $health"
    }
    fun setCropHealth(status: String){
        this.health=status
    }
    fun updateAge(){
        this.age++;
    }
}