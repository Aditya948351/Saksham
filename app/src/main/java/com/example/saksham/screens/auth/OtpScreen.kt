package com.example.saksham.screens.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun OtpScreen() {
    // This screen is no longer used and can be safely deleted.
    // It was part of the phone authentication flow which has been replaced
    // by email and password authentication.
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "This screen is obsolete.")
    }
}
