package com.kishibashi.androidapp.sample.di.primitive.data.location

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Looper
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.kishibashi.androidapp.sample.di.primitive.domain.location.Location
import com.kishibashi.androidapp.sample.di.primitive.domain.location.LocationRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

class LocationRepositoryImpl(
    private val context: Context
) : LocationRepository {

    private val locationProviderClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)
    private var locationCallback: LocationCallback? = null

    override fun observeLocationUpdates(
        priority: Int,
        intervalMillis: Int
    ): Flow<Location> = callbackFlow {
        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
            || ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_BACKGROUND_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return@callbackFlow
        }

        val request = LocationRequest.Builder(
            priority,
            intervalMillis.toLong()
        ).build()

        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val location = result.lastLocation ?: return
                trySend(
                    Location(
                        id = location.time.toString(),
                        latitude = location.latitude,
                        longitude = location.longitude,
                        timestamp = ZonedDateTime.ofInstant(
                            Instant.ofEpochMilli(location.time),
                            ZoneId.systemDefault()
                        )
                    )
                )
            }
        }

        locationProviderClient.requestLocationUpdates(
            request,
            callback,
            Looper.getMainLooper()
        ).addOnSuccessListener {
            locationCallback = callback
        }

        return@callbackFlow awaitClose {
            stopLocationUpdates()
        }
    }

    override fun stopLocationUpdates() {
        locationCallback?.let {
            locationProviderClient.removeLocationUpdates(it)
        }
        locationCallback = null
    }
}
