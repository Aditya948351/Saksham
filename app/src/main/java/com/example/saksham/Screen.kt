package com.example.saksham

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable

sealed class Screen(
    val route: String,
    @StringRes val label: Int, 
    val icon: @Composable () -> Unit
) {
    object Dashboard : Screen("dashboard", R.string.bottom_nav_dashboard, { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") })
    object Schemes : Screen("schemes", R.string.bottom_nav_schemes, { Icon(Icons.Default.Style, contentDescription = "Schemes") })
    object Social : Screen("social", R.string.bottom_nav_social, { Icon(Icons.Default.Campaign, contentDescription = "Social") })
    object Learn : Screen("learn", R.string.bottom_nav_learn, { Icon(Icons.Default.School, contentDescription = "Learn") })
}
