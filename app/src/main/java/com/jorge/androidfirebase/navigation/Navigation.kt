package com.jorge.androidfirebase.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jorge.androidfirebase.screens.Screen
import com.jorge.androidfirebase.screens.home.Home
import com.jorge.androidfirebase.screens.login.Login
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent

@Composable
fun Navigation(analytics: FirebaseAnalytics, navController: NavHostController = rememberNavController()) {
    Screen {
        NavHost(
            navController = navController,
            startDestination = Routes.Login.route
        ) {
            composable(Routes.Login.route) {
                Login(
                    analytics = analytics,
                    navigateToHome = {
                        navController.navigate(Routes.Home.route)
                    }
                )
            }
            composable(Routes.Home.route) {
                Home(analytics = analytics)
            }
        }
    }
}

@Composable
fun trackscreen(name: String, analytics: FirebaseAnalytics) {
    DisposableEffect(Unit) {
        onDispose {
            analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW) {
                param(FirebaseAnalytics.Param.SCREEN_NAME, name)
            }
        }
    }
}