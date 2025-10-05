package com.employeetracking.data.remote.dto

/**
 * Employee management DTOs
 */

// Employee requests
data class CreateEmployeeRequest(
    val name: String,
    val email: String,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String,
    val workEndTime: String,
    val workDays: List<Int>
)

data class UpdateEmployeeRequest(
    val name: String?,
    val email: String?,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String?,
    val workEndTime: String?,
    val workDays: List<Int>?,
    val isActive: Boolean?
)

// Employee responses
data class EmployeeResponse(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String,
    val workEndTime: String,
    val workDays: List<Int>,
    val isActive: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class EmployeeListResponse(
    val employees: List<EmployeeResponse>,
    val pagination: PaginationDto
)

// Work hours
data class WorkHoursResponse(
    val employeeId: String,
    val workHours: List<WorkHourDto>,
    val totalHours: Double,
    val overtimeHours: Double
)

data class WorkHourDto(
    val date: String,
    val startTime: String?,
    val endTime: String?,
    val totalHours: Double,
    val isOvertime: Boolean,
    val status: String
)

data class UpdateWorkHoursRequest(
    val workHours: List<WorkHourDto>
)

// Attendance
data class AttendanceResponse(
    val employeeId: String,
    val attendance: List<AttendanceDto>,
    val totalDays: Int,
    val presentDays: Int,
    val absentDays: Int
)

data class AttendanceDto(
    val date: String,
    val checkIn: String?,
    val checkOut: String?,
    val status: String,
    val location: LocationDto?
)

data class CheckInRequest(
    val location: LocationDto?,
    val timestamp: Long
)

data class CheckOutRequest(
    val location: LocationDto?,
    val timestamp: Long
)

data class LocationDto(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val address: String?
)
