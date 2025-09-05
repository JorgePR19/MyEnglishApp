package com.example.myenglishapp.ui.views.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.myenglishapp.ui.theme.MyEnglishAppTheme
import com.example.myenglishapp.ui.views.home.navigation.NavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyEnglishAppTheme {
                Scaffold { paddingValues ->
                    Surface(
                        modifier = Modifier.Companion
                            .padding(paddingValues)
                            .background(Color.Companion.White)
                            .fillMaxSize()
                    ) {
                        NavHost()
                    }
                }
            }
        }
    }
}