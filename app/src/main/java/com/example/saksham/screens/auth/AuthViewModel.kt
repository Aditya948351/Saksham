package com.example.saksham.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saksham.data.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = Firebase.auth
    private val firestore = FirebaseFirestore.getInstance()

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError

    private val _isLoginSuccessful = MutableStateFlow(false)
    val isLoginSuccessful: StateFlow<Boolean> = _isLoginSuccessful

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            try {
                auth.signInWithEmailAndPassword(email, password).await()
                _isLoginSuccessful.value = true
            } catch (e: Exception) {
                _authError.value = e.message
            }
        }
    }

    fun signUp(name: String, email: String, phoneNumber: String, password: String, location: GeoPoint?) {
        viewModelScope.launch {
            try {
                val authResult = auth.createUserWithEmailAndPassword(email, password).await()
                val firebaseUser = authResult.user
                if (firebaseUser != null) {
                    createUserInFirestore(firebaseUser.uid, name, email, phoneNumber, location)
                    _isLoginSuccessful.value = true
                }
            } catch (e: Exception) {
                _authError.value = e.message
            }
        }
    }

    private fun createUserInFirestore(uid: String, name: String, email: String, phoneNumber: String, location: GeoPoint?) {
        val locationData = if (location != null) {
            mapOf(
                "coordinates" to location,
                "address" to "Updating..."
            )
        } else {
            null
        }

        val user = User(uid = uid, name = name, email = email, phoneNumber = phoneNumber, location = locationData)
        firestore.collection("citizens").document(uid).set(user)
    }
    
    fun signOut() {
        auth.signOut()
    }

    fun clearError() {
        _authError.value = null
    }
}
