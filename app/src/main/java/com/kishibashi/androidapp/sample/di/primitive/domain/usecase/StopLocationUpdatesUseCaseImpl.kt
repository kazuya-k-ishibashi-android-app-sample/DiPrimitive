package com.kishibashi.androidapp.sample.di.primitive.domain.usecase

import android.util.Log
import com.kishibashi.androidapp.sample.di.primitive.domain.location.LocationRepository

class StopLocationUpdatesUseCaseImpl(
    private val locationRepository: LocationRepository
) : StopLocationUpdatesUseCase {
    override operator fun invoke() {
        Log.d(StopLocationUpdatesUseCaseImpl::class.java.simpleName, "invoke")
        locationRepository.stopLocationUpdates()
    }
}
