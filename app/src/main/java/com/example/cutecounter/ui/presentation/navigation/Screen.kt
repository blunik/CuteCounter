package com.example.cutecounter.ui.presentation.navigation

sealed class Screen(val route: String) {

    object CounterList : Screen("counter_list")
    object CounterDetail : Screen("counter_detail/{counterId}") {
        fun createRoute(id: Long) = "counter_detail/$id"
    }
}