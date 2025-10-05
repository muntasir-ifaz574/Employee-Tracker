package com.employeetracking.domain.usecases.tracking

import com.employeetracking.core.base.BaseUseCaseNoParams
import com.employeetracking.domain.entities.LocationEntity
import com.employeetracking.domain.repositories.LocationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) : BaseUseCaseNoParams<LocationEntity>() {
    
    override suspend fun execute(): LocationEntity {
        return locationRepository.getCurrentLocation().getOrThrow()
    }
}
