package com.employeetracking.domain.entities

import java.time.LocalDateTime

data class AlertEntity(
    val id: String,
    val userId: String,
    val type: AlertType,
    val message: String,
    val location: LocationEntity?,
    val timestamp: LocalDateTime,
    val isResolved: Boolean = false,
    val resolvedAt: LocalDateTime? = null,
    val priority: AlertPriority = AlertPriority.MEDIUM
)

enum class AlertType {
    PANIC_BUTTON,
    GEOFENCE_EXIT,
    GEOFENCE_ENTRY,
    WORK_HOURS_VIOLATION,
    DEVICE_TAMPERING,
    NETWORK_ISSUE,
    BATTERY_LOW
}

enum class AlertPriority {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}
