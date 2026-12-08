package com.diegofirebase.ui.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diegofirebase.ui.screens.HomeScreen
import com.diegofirebase.ui.screens.Screen
import com.diegofirebase.ui.screens.auth.ForgotPasswordScreen
import com.diegofirebase.ui.screens.auth.LoginScreen
import com.diegofirebase.ui.screens.auth.SignUpScreen
import com.diegofirebase.utils.AnalyticsManager
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Navigation(context: Context, navController: NavHostController = rememberNavController()) {
    val analytics = AnalyticsManager(context)

    Screen {
        NavHost(
            navController = navController,
            startDestination = if (FirebaseAuth.getInstance().currentUser != null) Routes.Home.route else Routes.Login.route
        ) {
            composable(Routes.Login.route) {
                LoginScreen(
                    analytics = analytics,
                    navigation = navController
                )
            }
            composable(Routes.Home.route) {
                HomeScreen(
                    analytics = analytics,
                    navigation = navController
                )
            }
            composable(Routes.SignUp.route) {
                SignUpScreen(
                    analytics = analytics,
                    navigation = navController
                )
            }
            composable(Routes.ForgotPassword.route) {
                ForgotPasswordScreen(
                    analytics = analytics,
                    navigation = navController
                )
            }
        }
    }
}
