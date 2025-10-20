package com.example.testapp2025.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testapp2025.ui.theme.Green

@Composable
fun NavigationDrawer(
    modifier: Modifier = Modifier,
    items: List<DrawerItem>,
    onItemSelected: (DrawerItem) -> Unit
){

    ModalDrawerSheet {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Green)
        ){
            Text(text = "")
        }
        HorizontalDivider()
        Column(
            modifier = Modifier
                .padding(8.dp)
        ){
            items.forEach { item ->
                NavigationDrawerItem(
                    label = { Text(text = item.label) },
                    selected = false,
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedIconColor = Green,
                        selectedTextColor = Green
                    ),
                    onClick = { onItemSelected(item) })
            }
        }
    }
}

class DrawerItem(
    val id:String,
    val label:String,
    val icon:ImageVector,

)