package com.employeetracking.data.mappers

import com.employeetracking.data.remote.dto.UserDto
import com.employeetracking.domain.entities.EmployeeEntity
import java.time.LocalDateTime
import javax.inject.Inject

class EmployeeMapper @Inject constructor() {
    
    fun toDomain(dto: UserDto): EmployeeEntity {
        return EmployeeEntity(
            id = dto.id,
            name = dto.name,
            email = dto.email,
            phoneNumber = dto.phoneNumber,
            department = dto.department,
            position = dto.position,
            workStartTime = dto.workStartTime,
            workEndTime = dto.workEndTime,
            workDays = dto.workDays,
            isActive = dto.isActive,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
    }
    
    fun toDto(entity: EmployeeEntity): UserDto {
        return UserDto(
            id = entity.id,
            name = entity.name,
            email = entity.email,
            phoneNumber = entity.phoneNumber,
            department = entity.department,
            position = entity.position,
            workStartTime = entity.workStartTime,
            workEndTime = entity.workEndTime,
            workDays = entity.workDays,
            isActive = entity.isActive
        )
    }
}
