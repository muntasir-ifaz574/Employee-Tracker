package com.employeetracking.data.remote.dto

/**
 * Alert and safety DTOs
 */

// Alert requests
data class CreateAlertRequest(
    val type: String,
    val message: String,
    val location: LocationDto?,
    val priority: String = "MEDIUM"
)

data class UpdateAlertRequest(
    val message: String?,
    val priority: String?,
    val status: String?
)

data class ResolveAlertRequest(
    val resolution: String,
    val resolvedBy: String
)

data class PanicAlertRequest(
    val message: String,
    val location: LocationDto?,
    val emergencyContacts: List<String>?
)

// Alert responses
data class AlertResponse(
    val id: String,
    val userId: String,
    val type: String,
    val message: String,
    val location: LocationDto?,
    val priority: String,
    val status: String,
    val timestamp: Long,
    val resolvedAt: String?,
    val resolvedBy: String?,
    val resolution: String?,
    val createdAt: String,
    val updatedAt: String
)

data class AlertListResponse(
    val alerts: List<AlertResponse>,
    val pagination: PaginationDto
)

data class AlertStatisticsResponse(
    val totalAlerts: Int,
    val resolvedAlerts: Int,
    val pendingAlerts: Int,
    val criticalAlerts: Int,
    val alertsByType: Map<String, Int>,
    val alertsByPriority: Map<String, Int>,
    val alertsByStatus: Map<String, Int>
)
