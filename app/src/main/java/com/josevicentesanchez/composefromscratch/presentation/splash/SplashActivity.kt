package com.josevicentesanchez.composefromscratch.presentation.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import com.josevicentesanchez.composefromscratch.presentation.detail.DetailActivity
import com.josevicentesanchez.composefromscratch.presentation.main.MainActivity
import com.josevicentesanchez.composefromscratch.ui.theme.ComposeFromScratchTheme
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ComposeFromScratchTheme {

                SplashScreen()

                LaunchedEffect(Unit) {
                    delay(2000)
                    goToDetail()
                }
            }
        }
    }

    private fun goToDetail() {
        startActivity(Intent(this, DetailActivity::class.java))
        finish()
    }
}