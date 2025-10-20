package com.example.testapp2025.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

sealed class Screens( val route:String) {
    data object Home:Screens("home")
    data object Live:Screens("live")
    data object Logout:Screens("logout")
    data object Notification:Screens("notification")
    data object Post:Screens("post")
    data object Profile:Screens("profile")
    data object Reel:Screens("reels")
    data object Search:Screens("search")
    data object Settings:Screens("settings")
    data object Story:Screens("story")
}
