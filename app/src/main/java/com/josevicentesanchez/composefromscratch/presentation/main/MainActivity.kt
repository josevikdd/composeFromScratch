package com.josevicentesanchez.composefromscratch.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.josevicentesanchez.composefromscratch.R
import com.josevicentesanchez.composefromscratch.presentation.main.screen1.Screen1
import com.josevicentesanchez.composefromscratch.presentation.main.screen2.Screen2
import com.josevicentesanchez.composefromscratch.presentation.main.screen3.Screen3
import com.josevicentesanchez.composefromscratch.ui.theme.ComposeFromScratchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFromScratchTheme {

                val navController = rememberNavController()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomNavigationBar(navController)
                    }
                    ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Destination.Screen1.name,
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                    ) {
                        composable(Destination.Screen1.name) {
                            Screen1()
                        }

                        composable(Destination.Screen2.name) {
                            Screen2()
                        }

                        composable(Destination.Screen3.name) {
                            Screen3()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navControler: NavHostController) {

    val backStackEntry by navControler.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == Destination.Screen1.name,
            onClick = {
                navControler.navigate(Destination.Screen1.name) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.house),
                    contentDescription = "Screen 1"
                )
            },
            label = {
                Text(text = "Screen 1")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Destination.Screen2.name,
            onClick = {
                navControler.navigate(Destination.Screen2.name) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon (
                    painter = painterResource(R.drawable.person),
                    contentDescription = "Screen 2"
                )
            },
            label = {
                Text(text = "Screen 2")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Destination.Screen3.name,
            onClick = {
                navControler.navigate(Destination.Screen3.name) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon (
                        painter = painterResource(R.drawable.tool_filled),
                        contentDescription = "Screen 3"
                        )
            },
            label = {
                Text(text = "Screen 3")
            }
        )
    }
}