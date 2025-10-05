package com.employeetracking.data.remote.dto

/**
 * Authentication DTOs
 */

// Login
data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: UserDto,
    val expiresIn: Long
)

// Register
data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val phoneNumber: String?,
    val department: String?,
    val position: String?
)

data class RegisterResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: UserDto,
    val expiresIn: Long
)

// Token refresh
data class RefreshTokenRequest(
    val refreshToken: String
)

data class RefreshTokenResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long
)

// Password management
data class ForgotPasswordRequest(
    val email: String
)

data class ResetPasswordRequest(
    val token: String,
    val newPassword: String
)

data class ChangePasswordRequest(
    val currentPassword: String,
    val newPassword: String
)

// User profile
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
    val isActive: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class UserProfileResponse(
    val user: UserDto
)

data class UpdateProfileRequest(
    val name: String?,
    val phoneNumber: String?,
    val department: String?,
    val position: String?,
    val workStartTime: String?,
    val workEndTime: String?,
    val workDays: List<Int>?
)
