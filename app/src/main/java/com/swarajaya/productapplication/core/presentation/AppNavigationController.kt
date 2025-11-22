package com.swarajaya.productapplication.core.presentation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.auth.presentation.LoginScreen
import com.swarajaya.productapplication.products.presentation.ProductDetailsScreen
import com.swarajaya.productapplication.products.presentation.ProductListScreen
import com.swarajaya.productapplication.utils.AppConstants


@Composable
fun AppNavigationController(
    navController: NavHostController,

    ) {

    NavHost(
        navController = navController,
        startDestination = AppNavigationScreen.SPLASH.name
    ) {
        composable(AppNavigationScreen.SPLASH.name) {
            SplashScreen(navController)
        }

        composable(AppNavigationScreen.LOGIN.name) {
            LoginScreen(navController)
        }

        composable(route = AppNavigationScreen.PRODUCT_LIST.name) {
            ProductListScreen(navController = navController, productViewModel = hiltViewModel())
        }

        composable(
            route = "${AppNavigationScreen.PRODUCT_DETAILS.name}/{${AppConstants.KEY_PRODUCT_ID}}",
            arguments = listOf(navArgument(AppConstants.KEY_PRODUCT_ID) {
                type = NavType.IntType
            })
        ) {
            // The ViewModel will automatically receive the 'productId'
            ProductDetailsScreen(navController = navController)
        }


    }
}


enum class AppNavigationScreen {
    SPLASH, // New screen
    LOGIN,
    PRODUCT_LIST,
    PRODUCT_DETAILS,
    USER_PROFILE,
    USER_LIST
}

val noBackButtonRoutes =
    setOf(AppNavigationScreen.LOGIN.name, AppNavigationScreen.PRODUCT_LIST.name)

fun String?.getScreenTitle(context: Context): String {
    return when (this) {
        AppNavigationScreen.PRODUCT_LIST.name -> context.getString(R.string.str_product_list)
        AppNavigationScreen.PRODUCT_DETAILS.name -> context.getString(R.string.str_product_details)
        else -> context.getString(R.string.app_name)
    }
}

