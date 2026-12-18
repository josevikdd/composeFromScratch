package com.josevicentesanchez.composefromscratch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.josevicentesanchez.composefromscratch.ui.theme.ComposeFromScratchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFromScratchTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomNavigationBar()
                    }
                    ) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(innerPadding).padding(16.dp)
                    ) {
                        Text (text = "Hello world.")
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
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
            selected = true,
            onClick = {},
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
            selected = true,
            onClick = {},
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