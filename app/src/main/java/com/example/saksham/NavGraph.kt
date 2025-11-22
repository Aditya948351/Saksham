package com.example.saksham

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saksham.screens.MainScreen
import com.example.saksham.screens.NoLoginMainScreen
import com.example.saksham.screens.auth.LoginScreen
import com.example.saksham.screens.auth.SignUpScreen
import com.example.saksham.screens.profile.ProfileScreen

@Composable
fun AuthedNavGraph(languageViewModel: LanguageViewModel, onLogout: () -> Unit) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Main") {
        composable("Main") {
            MainScreen(
                mainNavController = navController,
                languageViewModel = languageViewModel,
                onLogout = onLogout
            )
        }
        composable("Profile") {
            ProfileScreen()
        }
    }
}

@Composable
fun UnauthedNavGraph(languageViewModel: LanguageViewModel, onLoginSuccess: () -> Unit) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Main") {
        composable("Main") {
            NoLoginMainScreen(navController = navController, languageViewModel = languageViewModel)
        }
        composable("Login") {
            LoginScreen(navController = navController, onLoginSuccess = onLoginSuccess)
        }
        composable("SignUp") {
            SignUpScreen(navController = navController, onLoginSuccess = onLoginSuccess)
        }
    }
}
