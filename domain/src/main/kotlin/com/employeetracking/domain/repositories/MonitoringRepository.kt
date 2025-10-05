package com.employeetracking.domain.repositories

import kotlinx.coroutines.flow.Flow

interface MonitoringRepository {
    suspend fun startAppUsageTracking(): Result<Unit>
    suspend fun stopAppUsageTracking(): Result<Unit>
    suspend fun getAppUsageData(userId: String, startDate: Long, endDate: Long): Result<List<AppUsageData>>
    suspend fun startBrowsingTracking(): Result<Unit>
    suspend fun stopBrowsingTracking(): Result<Unit>
    suspend fun getBrowsingData(userId: String, startDate: Long, endDate: Long): Result<List<BrowsingData>>
    suspend fun getDeviceHealth(): Result<DeviceHealth>
    suspend fun blockUnauthorizedApps(apps: List<String>): Result<Unit>
    suspend fun unblockApps(): Result<Unit>
}

data class AppUsageData(
    val packageName: String,
    val appName: String,
    val usageTime: Long, // in milliseconds
    val timestamp: Long,
    val userId: String
)

data class BrowsingData(
    val url: String,
    val domain: String,
    val visitTime: Long,
    val duration: Long, // in milliseconds
    val userId: String
)

data class DeviceHealth(
    val batteryLevel: Int,
    val isCharging: Boolean,
    val networkType: String,
    val signalStrength: Int,
    val storageUsed: Long,
    val storageTotal: Long,
    val ramUsed: Long,
    val ramTotal: Long
)
