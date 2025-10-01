package com.kishibashi.androidapp.sample.di.primitive.domain.location

import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    fun observeLocationUpdates(
        priority: Int,
        intervalMillis: Int
    ): Flow<Location>

    fun stopLocationUpdates()
}
