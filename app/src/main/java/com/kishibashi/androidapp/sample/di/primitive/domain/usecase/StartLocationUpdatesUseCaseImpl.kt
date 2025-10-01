package com.kishibashi.androidapp.sample.di.primitive.domain.usecase

import android.util.Log
import com.kishibashi.androidapp.sample.di.primitive.domain.location.Location
import com.kishibashi.androidapp.sample.di.primitive.domain.location.LocationRepository
import kotlinx.coroutines.flow.Flow

class StartLocationUpdatesUseCaseImpl(
    private val locationRepository: LocationRepository
) : StartLocationUpdatesUseCase {
    override operator fun invoke(): Flow<Location> {
        Log.d(StartLocationUpdatesUseCaseImpl::class.java.simpleName, "invoke")
        return locationRepository.observeLocationUpdates(
            0,
            3_000
        )
    }
}
