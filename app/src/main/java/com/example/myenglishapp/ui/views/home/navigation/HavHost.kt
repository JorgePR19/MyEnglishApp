package com.example.myenglishapp.ui.views.home.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myenglishapp.utils.UIEvents
import com.example.myenglishapp.ui.views.home.MainViewModel
import com.example.myenglishapp.ui.views.home.screens.detail.DetailScreen
import com.example.myenglishapp.ui.views.home.screens.home.HomeScreen


@Composable
fun NavHost() {
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = hiltViewModel()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        mainViewModel.uiEvents.collect { event ->
            when (event) {
                is UIEvents.NavigateTo<*> -> {
                    when (val route = event.route) {
                        is DetailDestination -> navController.navigate(route)
                        is HomeDestination -> navController.navigate(route)
                    }
                }

                is UIEvents.ShowError -> {
                    Toast.makeText(context,event.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }



    NavHost(
        navController = navController,
        startDestination = HomeDestination
    ) {
        composable<HomeDestination> {
            HomeScreen(mainViewModel.legendList, mainViewModel::dispatch)
        }

        composable<DetailDestination> {
            DetailScreen(
                legendModel = mainViewModel.detailModel,
            )
        }
    }
}