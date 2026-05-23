package com.example.agrigrowthapplication.screens.dashboard

class DashboardPresenter(private var view: DashboardContract.View, private val model: DashboardModel): DashboardContract.Presenter {
    private val user=model.getUser()
    init{view.displayUser("Welcome, ${user.username}!")}
    override fun loadCrop() {
        view.displayCrops(user.crops)
    }
    override fun logout() {
        model.clearInfo()
    }

}