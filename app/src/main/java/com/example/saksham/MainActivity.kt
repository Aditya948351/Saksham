package com.example.saksham

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saksham.screens.AdityaScreen
import com.example.saksham.screens.DamonSalvatoreScreen
import com.example.saksham.screens.HarveySpecterScreen
import com.example.saksham.screens.HomeScreen
import com.example.saksham.screens.JohnSnowScreen
import com.example.saksham.screens.LearnScreen
import com.example.saksham.screens.LoginScreen
import com.example.saksham.screens.MainScreen
import com.example.saksham.screens.OnboardingScreen
import com.example.saksham.screens.SchemesScreen
import com.example.saksham.screens.SocialScreen
import com.example.saksham.screens.SplashScreen
import com.example.saksham.screens.ThomasShelbyScreen
import com.example.saksham.screens.TonyStarkScreen
import com.example.saksham.ui.theme.SakshamTheme
import java.util.Locale

class MainActivity : ComponentActivity() {

    private val languageViewModel: LanguageViewModel by viewModels()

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
                                MainScreen(mainNavController = navController, languageViewModel = languageViewModel)
                            }
                            composable("Login") {
                                LoginScreen()
                            }
                            composable("aditya_screen") { AdityaScreen() }
                            composable("tony_screen") { TonyStarkScreen() }
                            composable("hank_ways") { DamonSalvatoreScreen() }
                            composable("screen_4") { ThomasShelbyScreen() }
                            composable("screen_5") { JohnSnowScreen() }
                            composable("screen_6") { HarveySpecterScreen() }
                        }
                    }
                }
            }
        }
    }
}
