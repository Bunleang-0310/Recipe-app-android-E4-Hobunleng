package com.example.recipefinderapp_hobunleng.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipefinderapp_hobunleng.ui.components.BottomNavigationBar
import com.example.recipefinderapp_hobunleng.ui.screens.ExploreScreen
import com.example.recipefinderapp_hobunleng.ui.screens.FavoriteScreen
import com.example.recipefinderapp_hobunleng.ui.screens.HomeScreen
import com.example.recipefinderapp_hobunleng.ui.screens.MealDetailScreen
import com.example.recipefinderapp_hobunleng.ui.screens.MealListScreen
import com.example.recipefinderapp_hobunleng.ui.screens.OnboardingScreen
import com.example.recipefinderapp_hobunleng.ui.viewmodel.OnboardingViewModel

@Composable
fun RecipeFinderNavigation(
    onboardingViewModel: OnboardingViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val uiState by onboardingViewModel.uiState.collectAsState()
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.Explore.route,
        Screen.Favorite.route
    )
    
    if (!uiState.isLoading) {
        val startDestination = if (uiState.isOnboardingCompleted) {
            Screen.Home.route
        } else {
            Screen.Onboarding.route
        }
        
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    BottomNavigationBar(navController = navController)
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(Screen.Onboarding.route) {
                    OnboardingScreen(
                        onFinish = {
                            onboardingViewModel.completeOnboarding()
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Onboarding.route) { inclusive = true }
                            }
                        }
                    )
                }
                
                composable(Screen.Home.route) {
                    HomeScreen(
                        onMealClick = { mealId ->
                            navController.navigate(Screen.MealDetail.createRoute(mealId))
                        },
                        onCategoryClick = { category ->
                            navController.navigate(Screen.MealList.createRoute("category", category))
                        },
                        onAreaClick = { area ->
                            navController.navigate(Screen.MealList.createRoute("area", area))
                        }
                    )
                }
                
                composable(Screen.Explore.route) {
                    ExploreScreen(
                        onMealClick = { mealId ->
                            navController.navigate(Screen.MealDetail.createRoute(mealId))
                        }
                    )
                }
                
                composable(Screen.Favorite.route) {
                    FavoriteScreen(
                        onMealClick = { mealId ->
                            navController.navigate(Screen.MealDetail.createRoute(mealId))
                        }
                    )
                }
                
                composable(
                    route = Screen.MealDetail.route,
                    arguments = listOf(
                        navArgument("mealId") { type = NavType.StringType }
                    )
                ) {
                    MealDetailScreen(
                        onBackClick = { navController.popBackStack() }
                    )
                }
                
                composable(
                    route = Screen.MealList.route,
                    arguments = listOf(
                        navArgument("filterType") { type = NavType.StringType },
                        navArgument("filterValue") { type = NavType.StringType }
                    )
                ) {
                    MealListScreen(
                        onBackClick = { navController.popBackStack() },
                        onMealClick = { mealId ->
                            navController.navigate(Screen.MealDetail.createRoute(mealId))
                        }
                    )
                }
            }
        }
    }
}
