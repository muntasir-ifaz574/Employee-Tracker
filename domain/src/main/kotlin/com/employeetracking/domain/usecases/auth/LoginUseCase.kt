package com.employeetracking.domain.usecases.auth

import com.employeetracking.core.base.BaseUseCase
import com.employeetracking.domain.entities.EmployeeEntity
import com.employeetracking.domain.repositories.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) : BaseUseCase<LoginParams, EmployeeEntity>() {
    
    override suspend fun execute(parameters: LoginParams): EmployeeEntity {
        return authRepository.login(parameters.email, parameters.password).getOrThrow()
    }
}

data class LoginParams(
    val email: String,
    val password: String
)
