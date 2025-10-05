package com.employeetracking.data.remote.api

import com.employeetracking.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Location tracking API endpoints
 */
interface LocationApi {
    
    @POST("locations")
    suspend fun createLocation(
        @Header("Authorization") token: String,
        @Body request: CreateLocationRequest
    ): Response<LocationResponse>
    
    @GET("locations")
    suspend fun getLocations(
        @Header("Authorization") token: String,
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50
    ): Response<LocationListResponse>
    
    @GET("locations/{id}")
    suspend fun getLocation(
        @Header("Authorization") token: String,
        @Path("id") locationId: String
    ): Response<LocationResponse>
    
    @PUT("locations/{id}")
    suspend fun updateLocation(
        @Header("Authorization") token: String,
        @Path("id") locationId: String,
        @Body request: UpdateLocationRequest
    ): Response<LocationResponse>
    
    @DELETE("locations/{id}")
    suspend fun deleteLocation(
        @Header("Authorization") token: String,
        @Path("id") locationId: String
    ): Response<Unit>
    
    @POST("locations/bulk")
    suspend fun createBulkLocations(
        @Header("Authorization") token: String,
        @Body request: BulkLocationRequest
    ): Response<BulkLocationResponse>
    
    @GET("locations/geofences")
    suspend fun getGeofences(
        @Header("Authorization") token: String,
        @Query("userId") userId: String? = null
    ): Response<GeofenceListResponse>
    
    @POST("locations/geofences")
    suspend fun createGeofence(
        @Header("Authorization") token: String,
        @Body request: CreateGeofenceRequest
    ): Response<GeofenceResponse>
    
    @PUT("locations/geofences/{id}")
    suspend fun updateGeofence(
        @Header("Authorization") token: String,
        @Path("id") geofenceId: String,
        @Body request: UpdateGeofenceRequest
    ): Response<GeofenceResponse>
    
    @DELETE("locations/geofences/{id}")
    suspend fun deleteGeofence(
        @Header("Authorization") token: String,
        @Path("id") geofenceId: String
    ): Response<Unit>
}
