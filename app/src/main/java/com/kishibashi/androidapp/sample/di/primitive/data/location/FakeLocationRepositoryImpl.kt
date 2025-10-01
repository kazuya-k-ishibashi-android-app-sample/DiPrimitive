package com.kishibashi.androidapp.sample.di.primitive.data.location

import com.kishibashi.androidapp.sample.di.primitive.domain.location.Location
import com.kishibashi.androidapp.sample.di.primitive.domain.location.LocationRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.ZonedDateTime

class FakeLocationRepositoryImpl : LocationRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var job: Job? = null

    override fun observeLocationUpdates(
        priority: Int,
        intervalMillis: Int
    ): Flow<Location> = callbackFlow {
        job = scope.launch {
            while (isActive) {
                val now = ZonedDateTime.now()
                // 東京駅
                val location = Location(
                    id = now.toInstant().toEpochMilli().toString(),
                    latitude = 35.6812,
                    longitude = 139.7671,
                    timestamp = now
                )
                trySend(location)
                delay(intervalMillis.toLong())
            }
        }

        // Flow がキャンセルされたら Job を停止
        awaitClose { job?.cancel() }
    }

    override fun stopLocationUpdates() {
        job?.cancel()
    }
}
