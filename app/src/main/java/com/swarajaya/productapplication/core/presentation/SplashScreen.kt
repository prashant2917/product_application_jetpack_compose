package com.swarajaya.productapplication.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.swarajaya.productapplication.auth.presentation.viewmodel.LoginViewModel


@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: LoginViewModel = hiltViewModel() // Using LoginViewModel to access session logic
) {
    // This screen will be shown briefly while we check the session state.
    // You can add a logo or a loading indicator here.

    LaunchedEffect(Unit) {
        viewModel.checkSession().collect { hasSession ->
            val destination = if (hasSession) {
                AppNavigationScreen.PRODUCT_LIST.name
            } else {
                AppNavigationScreen.LOGIN.name
            }
            // Navigate and clear the splash screen from the back stack
            navController.navigate(destination) {
                popUpTo(AppNavigationScreen.SPLASH.name) {
                    inclusive = true
                }
            }
        }
    }
}
