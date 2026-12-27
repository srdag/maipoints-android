package com.example.maipoints

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

sealed class Screens(val route: String) {
    object LoginScreen: Screens("LoginScreen")
    object FirstRegisterScreen: Screens("FirstRegisterScreen")
    object SecondRegisterScreen: Screens("SecondRegisterScreen/{email}") {
        fun createRoute(mail: String): String = "SecondRegisterScreen/${Uri.encode(mail)}"
    }
}

@Composable
fun NavHost(
    navHostController: NavHostController,
    startDestination: String,
) {

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(Screens.LoginScreen.route) {

            val loginViewModel: LoginViewModel = viewModel()
            val loginUIState by loginViewModel.loginUIState.collectAsState()

            LoginScreen(
                onLogin = { email, password ->
                    loginViewModel.login(email, password)
                },
                loginUIState = loginUIState,
                onRegister = {
                    navHostController.navigate(Screens.FirstRegisterScreen.route)
                }
            )
        }

        composable(Screens.FirstRegisterScreen.route) {
            FirstRegisterScreen(
                onNext = { mail ->
                    navHostController.navigate(
                        Screens.SecondRegisterScreen.createRoute(mail)
                    )
                },
                onLogin = {
                    navHostController.popBackStack()
                },
                onBack = {
                    navHostController.popBackStack()
                }
            )
        }

        composable(
            route = Screens.SecondRegisterScreen.route,
            arguments = listOf(
                navArgument("email") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val email = backStackEntry.arguments
                ?.getString("email")
                .orEmpty()

            SecondRegisterScreen(
                email = email,
                onBack = {
                    navHostController.popBackStack()
                }
            )
        }
    }

}
