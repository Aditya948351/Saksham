package com.example.saksham.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.saksham.LanguageViewModel

@Composable
fun NoLoginMainScreen(navController: NavController, languageViewModel: LanguageViewModel) {
    Scaffold {
        Column(modifier = Modifier.padding(it)) {
            Button(
                onClick = { navController.navigate("Login") },
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Text("Login to access all features")
            }
            HomeScreen(navController = navController, languageViewModel = languageViewModel)
        }
    }
}
