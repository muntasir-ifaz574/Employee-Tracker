package com.employeetracking.domain.repositories

import com.employeetracking.domain.entities.EmployeeEntity
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<EmployeeEntity>
    suspend fun logout(): Result<Unit>
    suspend fun refreshToken(): Result<String>
    suspend fun isLoggedIn(): Boolean
    fun getCurrentUser(): Flow<EmployeeEntity?>
    suspend fun updateProfile(employee: EmployeeEntity): Result<EmployeeEntity>
}
