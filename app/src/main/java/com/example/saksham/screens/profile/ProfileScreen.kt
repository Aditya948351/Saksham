package com.example.saksham.screens.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.saksham.location.LocationViewModel

@Composable
fun ProfileScreen(locationViewModel: LocationViewModel) { 
    val profileViewModel: ProfileViewModel = viewModel()
    val user by profileViewModel.user.collectAsState()

    val currentLocation by locationViewModel.location.collectAsState()

    var aadhaarNumber by remember { mutableStateOf("") }
    var panName by remember { mutableStateOf("") }

    user?.let {
        aadhaarNumber = it.aadhaarNumber ?: ""
        panName = it.panNumber ?: ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (user == null) {
            CircularProgressIndicator()
        } else {
            Text("Name: ${user?.name ?: "N/A"}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Email: ${user?.email ?: "N/A"}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Phone: ${user?.phoneNumber ?: "N/A"}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            // Display the formatted address from the Firestore document
            Text("Saved Address:", fontWeight = FontWeight.Bold)
            val savedAddress = user?.location?.get("address") as? String
            Text(savedAddress ?: "Updating...", fontSize = 16.sp)

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = aadhaarNumber,
                onValueChange = { aadhaarNumber = it },
                label = { Text("Aadhaar Number") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = panName,
                onValueChange = { panName = it },
                label = { Text("Name as per PAN") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { profileViewModel.updateUserProfile(aadhaarNumber, panName) }) {
                Text("Update Profile")
            }
        }
    }
}
