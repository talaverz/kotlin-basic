package com.example.testapp2025.ui.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.testapp2025.ui.components.BottomBar
import com.example.testapp2025.ui.components.DrawerItem
import com.example.testapp2025.ui.components.NavigationDrawer
import com.example.testapp2025.ui.components.NavigationGraph
import com.example.testapp2025.ui.components.TopBar
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TestAppMain() {
    val navigationController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val (selectedIcon, setSelectedIcon) = remember {
        mutableStateOf(Icons.Default.Home)
    }

    val drawerItems = listOf(
        DrawerItem(id = "home", label = "Home", icon = Icons.Default.Home),
        DrawerItem(id = "profile", label = "Profile", icon = Icons.Default.Person),
        DrawerItem(id = "settings", label = "Settings", icon = Icons.Default.Settings),
        DrawerItem(id = "logout", label = "Logout", icon = Icons.Default.ArrowBack)
    )

    ModalNavigationDrawer(
        gesturesEnabled = true,
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawer(
                modifier = Modifier,
                items = drawerItems,
                onItemSelected = { item ->
                    coroutineScope.launch { drawerState.close() }
                    navigationController.navigate(item.id) { popUpTo(0) }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    title = "WhatsApp",
                    onMenuClick =
                    {
                        coroutineScope.launch {
                            drawerState.apply { if (isClosed) open() else close() }
                        }
                    }
                )
            },
            bottomBar = {
                BottomBar(
                    selectedIcon = selectedIcon,
                    onSelectedChange = { setSelectedIcon(it) },
                    onFabClick = { },
                    onNavClick = { route -> navigationController.navigate(route) { popUpTo(0) } }
                )
            }

        ) { innerPadding ->
            NavigationGraph(
                navigationController = navigationController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

