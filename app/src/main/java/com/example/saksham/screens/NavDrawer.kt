package com.example.saksham.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

// 1. Define a data model for your menu items to keep code clean
data class MenuItem(
    val id: String,
    val title: String,
    val route: String,
    val icon: ImageVector
)

@Composable
fun NavDrawer(
    navController: NavController,
    closeDrawer: () -> Unit, // Callback to close the drawer when an item is clicked
    onLogout: () -> Unit // Callback for logout
) {
    // 2. Define your specific menu list
    val items = listOf(
        MenuItem("1", "Aditya Patil", "aditya_screen", Icons.Default.Person),
        MenuItem("2", "Tony Stark", "tony_screen", Icons.Default.Person),
        MenuItem("3", "Demon Salvatore", "hank_ways", Icons.Default.Person),
        MenuItem("4", "Thomas Shelby", "screen_4", Icons.Default.Home),
        MenuItem("5", "John Snow", "screen_5", Icons.Default.Settings),
        MenuItem("6", "Harvey Specter", "screen_6", Icons.Default.Settings),
    )

    // 3. Get current route to highlight the selected item
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    // 4. ModalDrawerSheet is the standard Material 3 container for drawer content
    ModalDrawerSheet {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Saksham",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(16.dp))

            items.forEach { item ->
                NavigationDrawerItem(
                    label = { Text(text = item.title) },
                    icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                    selected = currentRoute == item.route,
                    onClick = {
                        // Navigate to the specific route
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }

                        // Closing drawer after clicking
                        closeDrawer()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            // Logout Button
            NavigationDrawerItem(
                label = { Text(text = "Logout") },
                icon = { Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "Logout") },
                selected = false,
                onClick = {
                    closeDrawer()
                    onLogout()
                },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
    }
}
