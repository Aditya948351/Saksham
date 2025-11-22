package com.example.saksham.workers

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import java.util.Locale
import kotlin.coroutines.resume

class LocationUpdateWorker(appContext: Context, workerParams: WorkerParameters) :
    CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(applicationContext)
        val firestore = FirebaseFirestore.getInstance()
        val currentUser = Firebase.auth.currentUser ?: return Result.failure()

        if (ActivityCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return Result.failure()
        }

        return try {
            val location = fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null).await()
            if (location != null) {
                val geoPoint = GeoPoint(location.latitude, location.longitude)
                val addressString = getAddressFromCoordinates(location.latitude, location.longitude)

                val locationData = mapOf(
                    "coordinates" to geoPoint,
                    "address" to addressString
                )

                firestore.collection("citizens").document(currentUser.uid)
                    .update("location", locationData)
                    .await()
                Result.success()
            } else {
                Result.failure()
            }
        } catch (e: Exception) {
            Result.failure()
        }
    }

    // This function is now a suspend function to handle the async Geocoder API correctly
    private suspend fun getAddressFromCoordinates(latitude: Double, longitude: Double): String {
        if (!Geocoder.isPresent()) {
            return "Geocoder not available"
        }
        val geocoder = Geocoder(applicationContext, Locale.getDefault())
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { continuation ->
                    geocoder.getFromLocation(latitude, longitude, 1) { addresses ->
                        if (continuation.isActive) { // Prevent resuming if coroutine was cancelled
                            if (addresses.isNotEmpty()) {
                                continuation.resume(formatAddress(addresses[0]))
                            } else {
                                continuation.resume("Address not found")
                            }
                        }
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                val addresses = geocoder.getFromLocation(latitude, longitude, 1)
                if (addresses?.isNotEmpty() == true) {
                    formatAddress(addresses[0])
                } else {
                    "Address not found"
                }
            }
        } catch (e: Exception) {
            "Error finding address: ${e.message}"
        }
    }

    private fun formatAddress(address: Address): String {
        val city = address.locality ?: ""
        val taluka = address.subAdminArea ?: ""
        val state = address.adminArea ?: ""
        val country = address.countryName ?: ""
        return listOf(city, taluka, state, country).filter { it.isNotEmpty() }.joinToString(", ")
    }

}
