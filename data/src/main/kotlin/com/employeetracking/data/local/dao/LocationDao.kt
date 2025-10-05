package com.employeetracking.data.local.dao

import androidx.room.*
import com.employeetracking.data.local.entities.LocationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {
    
    @Query("SELECT * FROM locations WHERE userId = :userId ORDER BY timestamp DESC")
    fun getLocationsByUser(userId: String): Flow<List<LocationEntity>>
    
    @Query("SELECT * FROM locations WHERE userId = :userId AND timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp DESC")
    fun getLocationsByUserAndTimeRange(
        userId: String,
        startTime: Long,
        endTime: Long
    ): Flow<List<LocationEntity>>
    
    @Query("SELECT * FROM locations WHERE isWorkLocation = 1 AND userId = :userId LIMIT 1")
    suspend fun getWorkLocation(userId: String): LocationEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocation(location: LocationEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocations(locations: List<LocationEntity>)
    
    @Update
    suspend fun updateLocation(location: LocationEntity)
    
    @Delete
    suspend fun deleteLocation(location: LocationEntity)
    
    @Query("DELETE FROM locations WHERE timestamp < :cutoffTime")
    suspend fun deleteOldLocations(cutoffTime: Long)
    
    @Query("SELECT * FROM locations ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestLocation(): LocationEntity?
}
