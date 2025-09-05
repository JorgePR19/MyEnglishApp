package com.example.myenglishapp.ui.views.login.navigation

import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myenglishapp.ui.views.home.MainActivity
import com.example.myenglishapp.ui.views.login.LoginActivity
import com.example.myenglishapp.utils.UIEvents
import com.example.myenglishapp.ui.views.login.LoginViewModel
import com.example.myenglishapp.ui.views.login.screens.login.LoginComposeView
import com.example.myenglishapp.ui.views.login.screens.register.RegisterComposeView
import com.example.myenglishapp.utils.UIEventsLogin

@Composable
fun LoginNavHost() {
    val navController = rememberNavController()
    val loginViewModel: LoginViewModel = hiltViewModel()
    val context = LocalContext.current
    val activity = (context as? LoginActivity)
    val focusManager: FocusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        loginViewModel.uiEvents.collect { event ->
            when (event) {
                is UIEventsLogin.NavigateTo<*> -> {
                    when (val route = event.route) {
                        is LoginDestination -> navController.navigate(route)
                        is RegisterDestination -> navController.navigate(route)
                    }
                }

                is UIEventsLogin.ShowError -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }

                UIEventsLogin.GoHome -> {
                    val intent = Intent(context, MainActivity::class.java)
                    context.startActivity(intent)
                    activity?.finish()
                }

                UIEventsLogin.ClearData -> {
                    focusManager.clearFocus()
                }
            }
        }
    }



    NavHost(
        navController = navController,
        startDestination = LoginDestination
    ) {
        composable<LoginDestination> {
            LoginComposeView(loginViewModel, loginViewModel::dispatch)
        }

        composable<RegisterDestination> {
            RegisterComposeView(loginViewModel::dispatch)
        }
    }
}