package com.example.testapp2025.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.testapp2025.ui.screens.Home
import com.example.testapp2025.ui.screens.Live
import com.example.testapp2025.ui.screens.Logout
import com.example.testapp2025.ui.screens.Notification
import com.example.testapp2025.ui.screens.Post
import com.example.testapp2025.ui.screens.Profile
import com.example.testapp2025.ui.screens.Reel
import com.example.testapp2025.ui.screens.Screens
import com.example.testapp2025.ui.screens.Search
import com.example.testapp2025.ui.screens.Settings
import com.example.testapp2025.ui.screens.Story

@Composable
fun NavigationGraph(
    navigationController: NavHostController,
    modifier:Modifier
){
    NavHost(
        navController = navigationController,
        startDestination = Screens.Home.route,
        modifier = Modifier
    ) {
        composable(Screens.Home.route){ Home(navController = navigationController)}
        composable(Screens.Live.route){ Live(navController = navigationController)}
        composable(Screens.Logout.route){ Logout(navController = navigationController)}
        composable(Screens.Notification.route){ Notification(navController = navigationController)}
        composable(Screens.Post.route){ Post(navController = navigationController)}
        composable(Screens.Profile.route){ Profile(navController = navigationController)}
        composable(Screens.Reel.route) { Reel(navController = navigationController)}
        composable(Screens.Search.route){ Search(navController = navigationController)}
        composable(Screens.Settings.route){ Settings(navController = navigationController)}
        composable(Screens.Story.route){ Story(navController = navigationController)}
    }

}