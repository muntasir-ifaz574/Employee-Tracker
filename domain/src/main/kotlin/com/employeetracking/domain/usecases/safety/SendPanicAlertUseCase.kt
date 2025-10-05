package com.employeetracking.domain.usecases.safety

import com.employeetracking.core.base.BaseUseCase
import com.employeetracking.domain.entities.AlertEntity
import com.employeetracking.domain.repositories.LocationRepository
import com.employeetracking.domain.repositories.NotificationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SendPanicAlertUseCase @Inject constructor(
    private val locationRepository: LocationRepository,
    private val notificationRepository: NotificationRepository
) : BaseUseCase<PanicAlertParams, Unit>() {
    
    override suspend fun execute(parameters: PanicAlertParams): Unit {
        // Get current location
        val location = locationRepository.getCurrentLocation().getOrNull()
        
        // Create panic alert
        val alert = AlertEntity(
            id = generateAlertId(),
            userId = parameters.userId,
            type = com.employeetracking.domain.entities.AlertType.PANIC_BUTTON,
            message = parameters.message,
            location = location,
            timestamp = java.time.LocalDateTime.now(),
            priority = com.employeetracking.domain.entities.AlertPriority.CRITICAL
        )
        
        // Send notification
        notificationRepository.sendNotification(
            title = "PANIC ALERT",
            message = alert.message,
            type = com.employeetracking.domain.repositories.NotificationType.ALERT
        )
    }
    
    private fun generateAlertId(): String {
        return "panic_${System.currentTimeMillis()}"
    }
}

data class PanicAlertParams(
    val userId: String,
    val message: String = "Employee activated panic button"
)
