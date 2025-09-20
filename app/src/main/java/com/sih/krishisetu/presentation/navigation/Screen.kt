package com.sih.krishisetu.presentation.navigation

sealed class Screen(val route: String) {
    object LanguageSelection : Screen("language_selection")
    object Auth : Screen("auth")
    object Dashboard : Screen("dashboard")
    object Chatbot : Screen("chatbot")
    object MarketPrice : Screen("market_price")
    object Tutorials : Screen("tutorials")
    object PestDetection : Screen("pest_detection")
    object Profile : Screen("profile")
}