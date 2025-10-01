package com.kishibashi.androidapp.sample.di.primitive

import com.kishibashi.androidapp.sample.di.primitive.data.location.FakeLocationRepositoryImpl
import com.kishibashi.androidapp.sample.di.primitive.data.location.LocationRepositoryImpl
import com.kishibashi.androidapp.sample.di.primitive.domain.location.LocationRepository
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StartLocationUpdatesUseCase
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StartLocationUpdatesUseCaseImpl
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StopLocationUpdatesUseCase
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StopLocationUpdatesUseCaseImpl

class Application : android.app.Application() {

    override fun onCreate() {
        super.onCreate()

        //val locationRepository = LocationRepositoryImpl(this)
        val locationRepository = FakeLocationRepositoryImpl()
        ServiceLocator.register(
            LocationRepository::class.java,
            locationRepository
        )

        val startLocationUpdatesUseCase = StartLocationUpdatesUseCaseImpl(locationRepository)
        ServiceLocator.register(
            StartLocationUpdatesUseCase::class.java,
            startLocationUpdatesUseCase
        )

        val stopLocationUpdatesUseCase = StopLocationUpdatesUseCaseImpl(locationRepository)
        ServiceLocator.register(
            StopLocationUpdatesUseCase::class.java,
            stopLocationUpdatesUseCase
        )
    }
}
