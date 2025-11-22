package com.example.saksham.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saksham.data.User
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class ProfileViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()
    private val currentUser = Firebase.auth.currentUser

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        if (currentUser == null) return

        viewModelScope.launch {
            try {
                val document = firestore.collection("citizens").document(currentUser.uid).get().await()
                val userProfile = document.toObject(User::class.java)
                _user.value = userProfile
            } catch (e: Exception) {
                // Handle error loading profile
            }
        }
    }

    fun updateUserProfile(aadhaar: String, panName: String) {
        if (currentUser == null) return

        val updates = mapOf(
            "aadhaarNumber" to aadhaar,
            "panNumber" to panName
        )

        viewModelScope.launch {
            try {
                firestore.collection("citizens").document(currentUser.uid).update(updates).await()
                // Optionally, reload the profile to show the updated data
                loadUserProfile()
            } catch (e: Exception) {
                // Handle error updating profile
            }
        }
    }
}
