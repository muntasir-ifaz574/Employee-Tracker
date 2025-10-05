package com.employeetracking.data.repositories

import com.employeetracking.core.base.BaseRepository
import com.employeetracking.data.local.preferences.AppPreferences
import com.employeetracking.data.mappers.EmployeeMapper
import com.employeetracking.data.remote.api.AuthApi
import com.employeetracking.data.remote.dto.*
import com.employeetracking.domain.entities.EmployeeEntity
import com.employeetracking.domain.repositories.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val appPreferences: AppPreferences,
    private val employeeMapper: EmployeeMapper
) : BaseRepository(), AuthRepository {
    
    override suspend fun login(email: String, password: String): Result<EmployeeEntity> {
        return safeApiCall {
            val request = LoginRequest(email, password)
            val token = appPreferences.getJwtToken() ?: ""
            val response = authApi.login(request)
            
            if (response.isSuccessful) {
                val loginResponse = response.body()!!
                
                // Save tokens
                appPreferences.saveJwtToken(loginResponse.accessToken)
                appPreferences.saveRefreshToken(loginResponse.refreshToken)
                appPreferences.saveUserId(loginResponse.user.id)
                appPreferences.setLoggedIn(true)
                
                // Convert to domain entity
                employeeMapper.toDomain(loginResponse.user)
            } else {
                throw Exception("Login failed: ${response.message()}")
            }
        }.let { result ->
            result.fold(
                onSuccess = { Result.success(it) },
                onFailure = { Result.failure(it) }
            )
        }
    }
    
    override suspend fun logout(): Result<Unit> {
        return safeApiCall {
            val token = appPreferences.getJwtToken() ?: ""
            authApi.logout(token)
            appPreferences.clearAll()
        }.let { result ->
            result.fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        }
    }
    
    override suspend fun refreshToken(): Result<String> {
        return safeApiCall {
            val refreshToken = appPreferences.getRefreshToken()
                ?: throw Exception("No refresh token available")
            
            val request = RefreshTokenRequest(refreshToken)
            val response = authApi.refreshToken(request)
            
            if (response.isSuccessful) {
                val refreshResponse = response.body()!!
                appPreferences.saveJwtToken(refreshResponse.accessToken)
                appPreferences.saveRefreshToken(refreshResponse.refreshToken)
                refreshResponse.accessToken
            } else {
                throw Exception("Token refresh failed: ${response.message()}")
            }
        }.let { result ->
            result.fold(
                onSuccess = { Result.success(it) },
                onFailure = { Result.failure(it) }
            )
        }
    }
    
    override suspend fun isLoggedIn(): Boolean {
        return appPreferences.isLoggedIn() && appPreferences.getJwtToken() != null
    }
    
    override fun getCurrentUser(): Flow<EmployeeEntity?> = flow {
        // This would typically fetch from local database
        // For now, return null as we don't have the full implementation
        emit(null)
    }
    
    override suspend fun updateProfile(employee: EmployeeEntity): Result<EmployeeEntity> {
        return safeApiCall {
            val token = appPreferences.getJwtToken() ?: ""
            val request = UpdateProfileRequest(
                name = employee.name,
                phoneNumber = employee.phoneNumber,
                department = employee.department,
                position = employee.position,
                workStartTime = employee.workStartTime,
                workEndTime = employee.workEndTime,
                workDays = employee.workDays
            )
            
            val response = authApi.updateProfile(token, request)
            
            if (response.isSuccessful) {
                val profileResponse = response.body()!!
                employeeMapper.toDomain(profileResponse.user)
            } else {
                throw Exception("Profile update failed: ${response.message()}")
            }
        }.let { result ->
            result.fold(
                onSuccess = { Result.success(it) },
                onFailure = { Result.failure(it) }
            )
        }
    }
}
