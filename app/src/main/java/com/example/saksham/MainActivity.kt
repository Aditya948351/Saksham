package com.example.saksham

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.IntentSender
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.saksham.location.LocationViewModel
import com.example.saksham.screens.OnboardingScreen
import com.example.saksham.screens.SplashScreen
import com.example.saksham.screens.auth.AuthViewModel
import com.example.saksham.ui.theme.SakshamTheme
import com.example.saksham.workers.LocationUpdateWorker
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import java.util.Locale
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    private val languageViewModel: LanguageViewModel by viewModels()
    private val locationViewModel: LocationViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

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

            RequestLocation(locationViewModel)

            // Reverted to Firebase for checking the login state
            var isLoggedIn by remember { mutableStateOf(Firebase.auth.currentUser != null) }

            LaunchedEffect(isLoggedIn) {
                val workManager = WorkManager.getInstance(context)
                if (isLoggedIn) {
                    val immediateUpdate = OneTimeWorkRequestBuilder<LocationUpdateWorker>().build()
                    workManager.enqueue(immediateUpdate)

                    val hourlyUpdate = PeriodicWorkRequestBuilder<LocationUpdateWorker>(
                        1, TimeUnit.HOURS
                    ).build()

                    workManager.enqueueUniquePeriodicWork(
                        "hourlyLocationUpdate",
                        ExistingPeriodicWorkPolicy.KEEP,
                        hourlyUpdate
                    )
                } else {
                    workManager.cancelUniqueWork("hourlyLocationUpdate")
                }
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
                                        authViewModel = authViewModel,
                                        locationViewModel = locationViewModel,
                                        onLogout = {
                                            authViewModel.signOut()
                                            isLoggedIn = false
                                        }
                                    )
                                } else {
                                    UnauthedNavGraph(
                                        languageViewModel = languageViewModel,
                                        authViewModel = authViewModel,
                                        locationViewModel = locationViewModel,
                                        onLoginSuccess = { isLoggedIn = true }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RequestLocation(locationViewModel: LocationViewModel) {
    val context = LocalContext.current
    val activity = context as? Activity ?: return

    val locationSettingsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult(),
        onResult = { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                locationViewModel.startLocationUpdates(context)
            }
        }
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (isGranted) {
                val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000).build()
                val builder = LocationSettingsRequest.Builder().addLocationRequest(locationRequest)
                val client = LocationServices.getSettingsClient(activity)
                val task = client.checkLocationSettings(builder.build())

                task.addOnSuccessListener { response ->
                    if (response.locationSettingsStates?.isLocationUsable == true) {
                        locationViewModel.startLocationUpdates(context)
                    }
                }

                task.addOnFailureListener { exception ->
                    if (exception is ResolvableApiException) {
                        try {
                            val intentSenderRequest = IntentSenderRequest.Builder(exception.resolution).build()
                            locationSettingsLauncher.launch(intentSenderRequest)
                        } catch (sendEx: IntentSender.SendIntentException) {
                            // Ignore the error.
                        }
                    }
                }
            }
        }
    )

    LaunchedEffect(key1 = Unit) {
        permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }
}
