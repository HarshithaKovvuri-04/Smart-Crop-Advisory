package com.sih.krishisetu.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import com.sih.krishisetu.presentation.ui.screens.AuthScreen
import com.sih.krishisetu.presentation.ui.screens.ChatbotScreen
import com.sih.krishisetu.presentation.ui.screens.DashboardScreen
import com.sih.krishisetu.presentation.ui.screens.LanguageSelectionScreen
import com.sih.krishisetu.presentation.ui.screens.MarketPriceScreen
import com.sih.krishisetu.presentation.ui.screens.PestDetectionScreen
import com.sih.krishisetu.presentation.ui.screens.ProfileScreen
import com.sih.krishisetu.presentation.ui.screens.TutorialScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.LanguageSelection.route
    ) {
        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(navController = navController)
        }
        composable(Screen.Auth.route) {
            AuthScreen(navController = navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(Screen.Chatbot.route) {
            ChatbotScreen(navController = navController)
        }
        composable(Screen.MarketPrice.route) {
            MarketPriceScreen(navController = navController)
        }
        composable(Screen.Tutorials.route) {
            TutorialScreen(navController = navController)
        }
        composable(Screen.PestDetection.route) {
            PestDetectionScreen(navController = navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}