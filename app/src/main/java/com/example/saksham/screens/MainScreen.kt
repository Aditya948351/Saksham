package com.example.saksham.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import com.airbnb.lottie.compose.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomAppBar
import androidx.compose.material.FabPosition
import androidx.compose.material.Scaffold
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Adb
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saksham.DigitalAssistantScreen
import com.example.saksham.LanguageViewModel
import com.example.saksham.MultiActionFAB
import com.example.saksham.R
import com.example.saksham.Screen
import java.util.Locale
import kotlinx.coroutines.launch
import kotlinx.serialization.EncodeDefault

@Composable
fun MainScreen(
    mainNavController: NavController, 
    languageViewModel: LanguageViewModel, 
    onLogout: () -> Unit
) {
    val navController = rememberNavController()
    val locale by languageViewModel.locale.collectAsState()
    val scaffoldState = rememberScaffoldState()
    val scope = rememberCoroutineScope()
    var showChatbot by remember { mutableStateOf(false) }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(painter = painterResource(id = R.drawable.sakshamlogo), contentDescription = stringResource(id = R.string.app_name))
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { scope.launch { scaffoldState.drawerState.open() } }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val newLocale = if (locale == Locale.ENGLISH) Locale.forLanguageTag("hi") else Locale.ENGLISH
                        languageViewModel.onLanguageChange(newLocale)
                    }) {
                        Icon(Icons.Default.Translate, contentDescription = "Language")
                    }
                    IconButton(onClick = { mainNavController.navigate("Profile") }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                    }
                }
            )
        },
        drawerContent = { 
            NavDrawer(
                navController = mainNavController, 
                closeDrawer = { scope.launch { scaffoldState.drawerState.close() } }, 
                onLogout = onLogout
            ) 
        },
        bottomBar = {
            BottomAppBar(cutoutShape = CircleShape) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val items = listOf(Screen.Dashboard, Screen.Schemes, Screen.Social, Screen.Learn)
                    // Left Items
                    IconButton(onClick = { navController.navigate(items[0].route) { popUpTo(navController.graph.findStartDestination().id) } }) {
                        items[0].icon()
                    }
                    IconButton(onClick = { navController.navigate(items[1].route) { popUpTo(navController.graph.findStartDestination().id) } }) {
                        items[1].icon()
                    }
                    // Center Spacer for the FAB
                    Spacer(modifier = Modifier.fillMaxWidth(0.2f))
                    // Right Items
                    IconButton(onClick = { navController.navigate(items[2].route) { popUpTo(navController.graph.findStartDestination().id) } }) {
                        items[2].icon()
                    }
                    IconButton(onClick = { navController.navigate(items[3].route) { popUpTo(navController.graph.findStartDestination().id) } }) {
                        items[3].icon()
                    }
                }
            }
        },
        floatingActionButton = {
            MultiActionFAB(onHomeClick = {}, onSettingsClick = {})
        },
        floatingActionButtonPosition = FabPosition.Center,
        isFloatingActionButtonDocked = true
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = Screen.Dashboard.route,
            ) {
                composable(Screen.Dashboard.route) { HomeScreen(navController, languageViewModel) }
                composable(Screen.Schemes.route) { SchemesScreen() }
                composable(Screen.Social.route) { SocialScreen() }
                composable(Screen.Learn.route) { LearnScreen() }
            }
            FloatingActionButton(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .clip(CircleShape)
                ,
                containerColor = Color(color = 0xFFFFEB3B),
                interactionSource = remember { MutableInteractionSource() },
                onClick = { showChatbot = true }
            ) {
                ChatbotLottieIcon()
            }
        }
    }
    if (showChatbot) {
        Dialog(onDismissRequest = { showChatbot = false }) {
            DigitalAssistantScreen(onDismiss = { showChatbot = false })
        }
    }
}

@Composable
fun ChatbotLottieIcon() {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.Url(
            "https://lottie.host/b9fc5468-0528-4e68-af5e-702aa3746208/NL3rtM3Hyh.lottie"
        )
    )
    LottieAnimation(
        composition = composition,
        iterations = LottieConstants.IterateForever,
        speed = 3f,
        modifier = Modifier.size(40.dp)
    )
}
