package com.example.saksham

import android.Manifest
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saksham.location.LocationViewModel
import com.example.saksham.screens.OnboardingScreen
import com.example.saksham.screens.SplashScreen
import com.example.saksham.screens.auth.AuthViewModel
import com.example.saksham.ui.theme.SakshamTheme
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import java.util.Locale

class MainActivity : ComponentActivity() {

    private val languageViewModel: LanguageViewModel by viewModels()
    private val locationViewModel: LocationViewModel by viewModels()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val locale by languageViewModel.locale.collectAsState()
            val context = LocalContext.current
            val resources = context.resources
            val configuration = resources.configuration
            configuration.setLocale(locale)
            val updatedContext = context.createConfigurationContext(configuration)

            // Correctly initialize login state by checking the current Firebase user
            var isLoggedIn by remember { mutableStateOf(Firebase.auth.currentUser != null) }
            val authViewModel: AuthViewModel = viewModel()

            val locationPermissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission(),
                onResult = { isGranted ->
                    if (isGranted) {
                        locationViewModel.startLocationUpdates(context)
                    }
                }
            )

            LaunchedEffect(Unit) {
                locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }

            CompositionLocalProvider(
                LocalContext provides updatedContext,
                LocalLayoutDirection provides LayoutDirection.Ltr
            ) {
                SakshamTheme {
                    Scaffold(
                        modifier = Modifier
                            .fillMaxSize()
                            .statusBarsPadding()
                            .navigationBarsPadding()
                    ) {
                        val navController = rememberNavController()
                        NavHost(
                            navController = navController,
                            startDestination = "Splash",
                        ) {
                            composable("Splash") {
                                SplashScreen(navController = navController)
                            }
                            composable("Onboarding") {
                                OnboardingScreen(
                                    navController = navController,
                                    languageViewModel = languageViewModel,
                                    onFinish = {
                                        navController.navigate("Main") {
                                            popUpTo("Onboarding") { inclusive = true }
                                        }
                                    }
                                )
                            }
                            composable("Main") {
                                if (isLoggedIn) {
                                    AuthedNavGraph(
                                        languageViewModel = languageViewModel,
                                        onLogout = {
                                            authViewModel.signOut()
                                            isLoggedIn = false
                                        }
                                    )
                                } else {
                                    UnauthedNavGraph(languageViewModel = languageViewModel) {
                                        isLoggedIn = true
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
