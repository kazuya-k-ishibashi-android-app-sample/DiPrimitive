package com.kishibashi.androidapp.sample.di.primitive.domain.location

import java.time.ZonedDateTime

data class Location(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val timestamp: ZonedDateTime
)
