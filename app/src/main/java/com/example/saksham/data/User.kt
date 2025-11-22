package com.example.saksham.data

import com.google.firebase.firestore.GeoPoint

// This class is now simpler as Parcelize is not needed for this structure anymore
// We will be creating a custom map to handle the location data
data class User(
    val uid: String = "",
    val name: String? = null,
    val email: String = "",
    val phoneNumber: String? = null,
    val aadhaarNumber: String? = null,
    val panNumber: String? = null,
    val location: Map<String, Any>? = null // Changed to a Map
)
