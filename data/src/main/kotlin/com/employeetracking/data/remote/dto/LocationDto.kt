package com.employeetracking.data.remote.dto

/**
 * Location tracking DTOs
 */

// Location requests
data class CreateLocationRequest(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val altitude: Double?,
    val speed: Float?,
    val bearing: Float?,
    val timestamp: Long,
    val isWorkLocation: Boolean = false
)

data class UpdateLocationRequest(
    val latitude: Double?,
    val longitude: Double?,
    val accuracy: Float?,
    val altitude: Double?,
    val speed: Float?,
    val bearing: Float?,
    val isWorkLocation: Boolean?
)

data class BulkLocationRequest(
    val locations: List<CreateLocationRequest>
)

// Location responses
data class LocationResponse(
    val id: String,
    val userId: String,
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val altitude: Double?,
    val speed: Float?,
    val bearing: Float?,
    val timestamp: Long,
    val isWorkLocation: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class LocationListResponse(
    val locations: List<LocationResponse>,
    val pagination: PaginationDto
)

data class BulkLocationResponse(
    val created: Int,
    val failed: Int,
    val errors: List<String>
)

// Geofence requests
data class CreateGeofenceRequest(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val radius: Float,
    val type: String,
    val isActive: Boolean = true
)

data class UpdateGeofenceRequest(
    val name: String?,
    val latitude: Double?,
    val longitude: Double?,
    val radius: Float?,
    val type: String?,
    val isActive: Boolean?
)

// Geofence responses
data class GeofenceResponse(
    val id: String,
    val userId: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val radius: Float,
    val type: String,
    val isActive: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class GeofenceListResponse(
    val geofences: List<GeofenceResponse>,
    val pagination: PaginationDto
)

// Common DTOs
data class PaginationDto(
    val page: Int,
    val limit: Int,
    val total: Int,
    val totalPages: Int,
    val hasNext: Boolean,
    val hasPrev: Boolean
)
