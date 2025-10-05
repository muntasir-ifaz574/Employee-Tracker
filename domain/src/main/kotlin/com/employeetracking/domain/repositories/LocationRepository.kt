package com.employeetracking.domain.repositories

import com.employeetracking.domain.entities.LocationEntity
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    suspend fun getCurrentLocation(): Result<LocationEntity>
    suspend fun startLocationTracking(): Result<Unit>
    suspend fun stopLocationTracking(): Result<Unit>
    suspend fun isLocationTrackingActive(): Boolean
    fun getLocationUpdates(): Flow<LocationEntity>
    suspend fun saveLocation(location: LocationEntity): Result<Unit>
    suspend fun getLocationHistory(userId: String, startDate: Long, endDate: Long): Result<List<LocationEntity>>
    suspend fun registerGeofence(latitude: Double, longitude: Double, radius: Float, requestId: String): Result<Unit>
    suspend fun removeGeofence(requestId: String): Result<Unit>
    suspend fun getGeofenceTransitions(): Flow<GeofenceTransition>
}

data class GeofenceTransition(
    val requestId: String,
    val transitionType: Int, // Geofence.GEOFENCE_TRANSITION_ENTER or EXIT
    val location: LocationEntity,
    val timestamp: Long
)
