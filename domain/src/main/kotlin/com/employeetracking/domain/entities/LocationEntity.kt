package com.employeetracking.domain.entities

import java.time.LocalDateTime

data class LocationEntity(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val altitude: Double?,
    val speed: Float?,
    val bearing: Float?,
    val timestamp: LocalDateTime,
    val userId: String,
    val isWorkLocation: Boolean = false
)
