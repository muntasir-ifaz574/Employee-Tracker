package com.employeetracking.domain.entities

import java.time.LocalDateTime

data class EmployeeEntity(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String, // HH:mm format
    val workEndTime: String,   // HH:mm format
    val workDays: List<Int>,   // 1-7 (Monday-Sunday)
    val isActive: Boolean = true,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)
