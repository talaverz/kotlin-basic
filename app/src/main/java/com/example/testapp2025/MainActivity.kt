package com.example.testapp2025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.testapp2025.ui.components.TopBar
import com.example.testapp2025.ui.screens.TestAppMain
import com.example.testapp2025.ui.theme.TestApp2025Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setContent {
            TestApp2025Theme {
                TestAppMain()
            }
        }
    }
}
