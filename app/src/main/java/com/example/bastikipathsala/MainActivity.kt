package com.example.bastikipathsala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.bastikipathsala.ui.screens.navigation.Navigation
import com.example.bastikipathsala.ui.theme.BastiKiPathShalaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController=rememberNavController()
            BastiKiPathShalaTheme{
                Navigation(navController)
            }
        }
    }
}

