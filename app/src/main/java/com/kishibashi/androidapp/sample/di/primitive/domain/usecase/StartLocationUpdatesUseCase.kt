package com.kishibashi.androidapp.sample.di.primitive.domain.usecase

import com.kishibashi.androidapp.sample.di.primitive.domain.location.Location
import kotlinx.coroutines.flow.Flow

interface StartLocationUpdatesUseCase {
    operator fun invoke(): Flow<Location>
}
