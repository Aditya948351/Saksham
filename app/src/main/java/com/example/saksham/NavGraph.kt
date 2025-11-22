package com.example.saksham

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saksham.location.LocationViewModel
import com.example.saksham.screens.MainScreen
import com.example.saksham.screens.NoLoginMainScreen
import com.example.saksham.screens.auth.AuthViewModel
import com.example.saksham.screens.auth.LoginScreen
import com.example.saksham.screens.auth.SignUpScreen
import com.example.saksham.screens.profile.ProfileScreen

@Composable
fun AuthedNavGraph(
    languageViewModel: LanguageViewModel,
    authViewModel: AuthViewModel,
    locationViewModel: LocationViewModel, // Already here, great.
    onLogout: () -> Unit
) {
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
            // Pass the single, correct locationViewModel instance to the ProfileScreen
            ProfileScreen(locationViewModel = locationViewModel)
        }
    }
}

@Composable
fun UnauthedNavGraph(
    languageViewModel: LanguageViewModel,
    authViewModel: AuthViewModel,
    locationViewModel: LocationViewModel,
    onLoginSuccess: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Main") {
        composable("Main") {
            NoLoginMainScreen(navController = navController, languageViewModel = languageViewModel)
        }
        composable("Login") {
            LoginScreen(
                navController = navController,
                authViewModel = authViewModel,
                onLoginSuccess = onLoginSuccess
            )
        }
        composable("SignUp") {
            SignUpScreen(
                navController = navController,
                authViewModel = authViewModel,
                locationViewModel = locationViewModel,
                onLoginSuccess = onLoginSuccess
            )
        }
    }
}
