package com.hareem.nobelprizewinners.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object LaureatesList : Screen("laureates_list")
    object LaureateDetail : Screen("laureate_detail/{laureateId}") {
        fun createRoute(laureateId: String) = "laureate_detail/$laureateId"
    }
}
