package com.example.testapp2025.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.testapp2025.ui.theme.Green

@Composable
fun BottomBar(
    modifier:Modifier = Modifier,
    selectedIcon:ImageVector,
    onSelectedChange: (ImageVector) -> Unit,
    onFabClick: () -> Unit,
    onNavClick: (route: String) -> Unit
){
    BottomAppBar(containerColor = Green) {
        IconButton(
            onClick = {
                onSelectedChange(Icons.Default.Home)
                onNavClick("home")
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Home",
                tint = if(selectedIcon == Icons.Default.Home) Color.White else Color.DarkGray
            )
        }

        IconButton(
            onClick = {
                onSelectedChange(Icons.Default.Search)
                onNavClick("search")
             },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Search ,
                contentDescription = "search",
                tint = if(selectedIcon == Icons.Default.Search) Color.White else Color.DarkGray
            )
        }

        Box(
            modifier = Modifier
                .padding(16.dp)
                .weight(1f)
        ){
            FloatingActionButton(
                onClick = {
                    onFabClick
                }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Green
                )
            }
        }

        IconButton(
            onClick = {
                onSelectedChange(Icons.Default.Notifications)
                onNavClick("notification")
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "notification",
                tint = if(selectedIcon == Icons.Default.Notifications) Color.White else Color.DarkGray
            )
        }

        IconButton(
            onClick = {
                onSelectedChange(Icons.Default.Person)
                onNavClick("profile")
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "person",
                tint = if(selectedIcon == Icons.Default.Person) Color.White else Color.DarkGray
            )
        }
    }
}