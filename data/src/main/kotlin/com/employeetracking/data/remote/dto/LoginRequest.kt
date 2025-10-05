package com.employeetracking.data.remote.dto

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: UserDto
)

data class UserDto(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String,
    val workEndTime: String,
    val workDays: List<Int>,
    val isActive: Boolean
)

data class RefreshTokenRequest(
    val refreshToken: String
)

data class RefreshTokenResponse(
    val accessToken: String,
    val refreshToken: String
)
