package com.employeetracking.domain.repositories

import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    suspend fun sendNotification(title: String, message: String, type: NotificationType): Result<Unit>
    suspend fun scheduleNotification(title: String, message: String, delayMillis: Long): Result<Unit>
    suspend fun cancelNotification(notificationId: Int): Result<Unit>
    suspend fun cancelAllNotifications(): Result<Unit>
    fun getNotificationUpdates(): Flow<NotificationData>
}

data class NotificationData(
    val id: Int,
    val title: String,
    val message: String,
    val type: NotificationType,
    val timestamp: Long,
    val isRead: Boolean = false
)

enum class NotificationType {
    LOCATION_UPDATE,
    ALERT,
    MESSAGE,
    SYSTEM,
    WORK_HOURS
}
