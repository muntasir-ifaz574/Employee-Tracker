package com.employeetracking.domain.repositories

import kotlinx.coroutines.flow.Flow

interface SyncRepository {
    suspend fun syncOfflineData(): Result<Unit>
    suspend fun isOnline(): Boolean
    suspend fun getPendingSyncItems(): Result<List<SyncItem>>
    suspend fun markAsSynced(syncItemId: String): Result<Unit>
    suspend fun retryFailedSync(): Result<Unit>
    fun getSyncStatus(): Flow<SyncStatus>
}

data class SyncItem(
    val id: String,
    val type: SyncItemType,
    val data: String, // JSON string
    val timestamp: Long,
    val retryCount: Int = 0,
    val maxRetries: Int = 3
)

enum class SyncItemType {
    LOCATION,
    APP_USAGE,
    BROWSING_DATA,
    ALERT,
    MESSAGE
}

data class SyncStatus(
    val isSyncing: Boolean,
    val pendingItems: Int,
    val lastSyncTime: Long?,
    val error: String? = null
)
