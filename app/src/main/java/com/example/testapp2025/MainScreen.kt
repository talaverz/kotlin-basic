package com.example.testapp2025

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testapp2025.reusables.CustomText
import com.example.testapp2025.ui.screens.Home
import com.example.testapp2025.ui.screens.Notification
import com.example.testapp2025.ui.screens.Post
import com.example.testapp2025.ui.screens.Profile
import com.example.testapp2025.ui.screens.Screens
import com.example.testapp2025.ui.screens.Search
import com.example.testapp2025.ui.screens.Settings
import com.example.testapp2025.ui.theme.Green
import kotlinx.coroutines.launch
/*
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(){
    val navigationController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val selected = remember{
        mutableStateOf(Icons.Default.Home)
    }

    val sheetState = rememberModalBottomSheetState()

    var showBottomSheet by remember{
        mutableStateOf(false)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .background(Green)
                ){
                    Text("")
                }
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Home", color = Green) },
                    icon = { Icon(imageVector = Icons.Default.Home, contentDescription = "home", tint = Green ) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch {
                            drawerState.close()
                        }
                        navigationController.navigate(Screens.Home.route){
                            popUpTo(0)
                        }
                    })
                NavigationDrawerItem(
                    label = { Text("Profile", color= Green) },
                    icon = { Icon(imageVector = Icons.Default.Person, contentDescription = "profile", tint = Green) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch {
                            drawerState.close()
                        }
                        navigationController.navigate(Screens.Profile.route){
                            popUpTo(0)
                        }
                    })
                NavigationDrawerItem(
                    label = { Text("Settings", color = Green) },
                    icon = { Icon(imageVector = Icons.Default.Settings, contentDescription = "settings", tint = Green ) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch {
                            drawerState.close()
                        }
                        navigationController.navigate(Screens.Settings.route){
                            popUpTo(0)
                        }
                    })
            }
        },
    ) {
        Scaffold(
            topBar = {
                val coroutineScope = rememberCoroutineScope()
                TopAppBar(
                    title = { Text("WhatsApp") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Green,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                coroutineScope.launch { drawerState.open() }
                            }) {
                            Icon(imageVector = Icons.Rounded.Menu, contentDescription = "menu")
                        }
                    },
                )
            },
            bottomBar = {
                BottomAppBar(containerColor = Green) {
                    IconButton(
                        onClick = {
                            selected.value = Icons.Default.Home
                                navigationController.navigate(Screens.Home.route) {
                                    popUpTo(0)
                                }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "home",
                            modifier = Modifier.size(26.dp),
                            tint = if (selected.value == Icons.Default.Home) Color.White else Color.DarkGray
                        )
                    }
                    IconButton(
                        onClick = {
                            selected.value = Icons.Default.Search
                                navigationController.navigate(Screens.Search.route) {
                                    popUpTo(0)
                                }
                        },
                        modifier = Modifier.weight(
                            1f
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "search",
                            modifier = Modifier.size(26.dp),
                            tint = if(selected.value == Icons.Default.Search) Color.White else Color.DarkGray
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        FloatingActionButton(
                            onClick = {
                                showBottomSheet = true

                            },
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add",
                                modifier = Modifier.size(26.dp),
                                tint = Green
                            )
                        }
                    }
                    IconButton(
                        onClick = {
                            selected.value = Icons.Default.Notifications
                                navigationController.navigate(Screens.Notification.route) {
                                    popUpTo(0)
                                }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "notifications",
                            modifier = Modifier.size(26.dp),
                            tint = if (selected.value == Icons.Default.Notifications) Color.White else Color.DarkGray
                        )
                    }
                    IconButton(
                        onClick = {
                            selected.value = Icons.Default.Person
                                navigationController.navigate(Screens.Profile.route) {
                                    popUpTo(0)
                                }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile",
                            modifier = Modifier.size(26.dp),
                            tint = if (selected.value == Icons.Default.Person) Color.White else Color.DarkGray
                        )
                    }
                }

            }
        ) {
            NavHost(
                navController = navigationController,
                startDestination = Screens.Home.route
            ) {
                composable(Screens.Home.route) { Home(navController = navigationController) }
                composable(Screens.Profile.route) { Profile(navController = navigationController) }
                composable(Screens.Settings.route) { Settings(navController = navigationController) }
                composable(Screens.Search.route) { Search(navController = navigationController) }
                composable(Screens.Notification.route) { Notification(navController = navigationController) }
                composable(Screens.Post.route) { Post(navController = navigationController) }

            }
        }
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    BottomSheetItem(
                        icon = Icons.Default.ThumbUp,
                        title = "Create a Post"
                    ) {
                        showBottomSheet = false
                        navigationController.navigate(Screens.Post.route) {
                            popUpTo(0)
                        }
                    }
                    BottomSheetItem(
                        icon = Icons.Default.Star,
                        title = "Add a Story"
                    ) {
                        showBottomSheet = false
                        navigationController.navigate(Screens.Post.route) {
                            popUpTo(0)
                        }
                    }
                    BottomSheetItem(
                        icon = Icons.Default.PlayArrow,
                        title = "Create a Reel"
                    ) {
                        showBottomSheet = false
                        navigationController.navigate(Screens.Post.route) {
                            popUpTo(0)
                        }
                    }
                    BottomSheetItem(
                        icon = Icons.Default.Favorite,
                        title = "Go Live"
                    ) {
                        showBottomSheet = false
                        navigationController.navigate(Screens.Post.route) {
                            popUpTo(0)
                        }
                    }
                }
            }

        }

    }
}
@Composable
fun BottomSheetItem(
    icon: ImageVector,
    title: String,
    onClick: ()-> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(icon, contentDescription = null, tint = Green)
        CustomText(text = title, color = Green, fontSize = 22.sp)

    }
    }


 */