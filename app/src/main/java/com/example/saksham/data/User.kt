package com.example.saksham.data

import android.os.Parcel
import android.os.Parcelable
import com.google.firebase.firestore.GeoPoint
import kotlinx.parcelize.Parceler
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.WriteWith

@Parcelize
data class User(
    val uid: String = "",
    val email: String = "",
    val name: String? = null,
    val aadhaarNumber: String? = null,
    val panNumber: String? = null,
    val location: @WriteWith<GeoPointParceler> GeoPoint? = null
) : Parcelable

object GeoPointParceler : Parceler<GeoPoint?> {
    override fun create(parcel: Parcel): GeoPoint? {
        val lat = parcel.readDouble()
        val lon = parcel.readDouble()
        // A simple check to see if the data indicates a null value was written.
        return if (lat == -1.0 && lon == -1.0) null else GeoPoint(lat, lon)
    }

    override fun GeoPoint?.write(parcel: Parcel, flags: Int) {
        // If null, write sentinel values. Otherwise, write the actual data.
        parcel.writeDouble(this?.latitude ?: -1.0)
        parcel.writeDouble(this?.longitude ?: -1.0)
    }
}
