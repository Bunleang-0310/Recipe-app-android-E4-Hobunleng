package com.example.recipefinderapp_hobunleng.ui.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Favorite : Screen("favorite")
    object MealDetail : Screen("meal_detail/{mealId}") {
        fun createRoute(mealId: String) = "meal_detail/$mealId"
    }
    object MealList : Screen("meal_list/{filterType}/{filterValue}") {
        fun createRoute(filterType: String, filterValue: String) = "meal_list/$filterType/$filterValue"
    }
}

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: String
) {
    object Home : BottomNavItem("home", "Home", "home")
    object Explore : BottomNavItem("explore", "Explore", "explore")
    object Favorite : BottomNavItem("favorite", "Favourite", "favorite")
}
