package com.example.bastikipathsala.ui.screens.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.bastikipathsala.ui.screens.navigation.NavRoutes

@Composable
fun BottomBar(
    index: Int?,
    navController: NavController
){
    var clickedIndex by remember{
        mutableStateOf(index)
    }

        NavigationBar (
            containerColor = MaterialTheme.colorScheme.background,
        ){
            NavigationBarItem(
                selected = index==0,
                onClick = {
                    clickedIndex=0
                    if(clickedIndex!=index){
                        navController.navigate(NavRoutes.Home.route)
                    }
                },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text(text = "Home") },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.secondary,
//                    unselectedIconColor = Color.Gray,
//                    selectedTextColor = Color.Blue,
//                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.LightGray // background highlight for selected
                )

            )
            NavigationBarItem(
                selected = index==1,
                onClick = {
                    clickedIndex=1
                    if(clickedIndex!=index){
                        navController.navigate(NavRoutes.About.route)
                    }

                },
                icon = { Icon(Icons.Default.Person, contentDescription = "about") },
                label={Text(text="about")},
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.secondary,
                    indicatorColor = Color.LightGray // background highlight for selected
                )

            )
            NavigationBarItem(
                selected = index==2,
                onClick = {
                    clickedIndex=2
                    if(clickedIndex!=index){
                        navController.navigate(NavRoutes.Form.route)
                    }
                },
                icon = { Icon(Icons.Default.Email, contentDescription = "form") },
                label={Text(text="form")},
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.secondary,
                    indicatorColor = Color.LightGray // background highlight for selected
                )
            )

        }
}