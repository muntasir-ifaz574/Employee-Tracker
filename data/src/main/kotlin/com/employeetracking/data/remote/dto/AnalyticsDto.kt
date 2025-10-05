package com.employeetracking.data.remote.dto

/**
 * Analytics and reporting DTOs
 */

// Dashboard
data class DashboardResponse(
    val summary: DashboardSummaryDto,
    val recentActivity: List<ActivityDto>,
    val alerts: List<AlertSummaryDto>,
    val location: LocationSummaryDto
)

data class DashboardSummaryDto(
    val totalEmployees: Int,
    val activeEmployees: Int,
    val totalAlerts: Int,
    val pendingAlerts: Int,
    val todayAttendance: Int,
    val averageWorkHours: Double
)

data class ActivityDto(
    val id: String,
    val type: String,
    val message: String,
    val timestamp: Long,
    val userId: String
)

data class AlertSummaryDto(
    val id: String,
    val type: String,
    val priority: String,
    val status: String,
    val timestamp: Long
)

data class LocationSummaryDto(
    val currentLocation: LocationDto?,
    val isInWorkArea: Boolean,
    val lastUpdate: Long
)

// Location Analytics
data class LocationAnalyticsResponse(
    val totalLocations: Int,
    val workLocations: Int,
    val homeLocations: Int,
    val otherLocations: Int,
    val averageAccuracy: Double,
    val locationHistory: List<LocationDataPointDto>
)

data class LocationDataPointDto(
    val date: String,
    val count: Int,
    val workLocations: Int,
    val homeLocations: Int,
    val otherLocations: Int
)

// Attendance Analytics
data class AttendanceAnalyticsResponse(
    val totalDays: Int,
    val presentDays: Int,
    val absentDays: Int,
    val lateDays: Int,
    val earlyDays: Int,
    val attendanceRate: Double,
    val averageWorkHours: Double,
    val attendanceHistory: List<AttendanceDataPointDto>
)

data class AttendanceDataPointDto(
    val date: String,
    val status: String,
    val workHours: Double,
    val checkIn: String?,
    val checkOut: String?
)

// Productivity Analytics
data class ProductivityAnalyticsResponse(
    val totalWorkHours: Double,
    val productiveHours: Double,
    val breakHours: Double,
    val overtimeHours: Double,
    val productivityScore: Double,
    val productivityHistory: List<ProductivityDataPointDto>
)

data class ProductivityDataPointDto(
    val date: String,
    val workHours: Double,
    val productiveHours: Double,
    val productivityScore: Double
)

// Reports
data class ReportResponse(
    val reportId: String,
    val type: String,
    val format: String,
    val downloadUrl: String?,
    val generatedAt: String,
    val expiresAt: String?
)

data class ExportResponse(
    val exportId: String,
    val type: String,
    val format: String,
    val downloadUrl: String?,
    val generatedAt: String,
    val expiresAt: String?
)
