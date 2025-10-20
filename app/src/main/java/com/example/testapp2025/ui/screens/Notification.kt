package com.example.testapp2025.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.testapp2025.reusables.CustomText
import com.example.testapp2025.ui.theme.Green

@Composable
fun Notification(navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        CustomText(text = "Notification", color = Green, fontSize = 32.sp)
    }
}