package com.employeetracking.data.remote.api

import com.employeetracking.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Alert and safety API endpoints
 */
interface AlertApi {
    
    @POST("alerts")
    suspend fun createAlert(
        @Header("Authorization") token: String,
        @Body request: CreateAlertRequest
    ): Response<AlertResponse>
    
    @GET("alerts")
    suspend fun getAlerts(
        @Header("Authorization") token: String,
        @Query("userId") userId: String? = null,
        @Query("type") type: String? = null,
        @Query("status") status: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50
    ): Response<AlertListResponse>
    
    @GET("alerts/{id}")
    suspend fun getAlert(
        @Header("Authorization") token: String,
        @Path("id") alertId: String
    ): Response<AlertResponse>
    
    @PUT("alerts/{id}")
    suspend fun updateAlert(
        @Header("Authorization") token: String,
        @Path("id") alertId: String,
        @Body request: UpdateAlertRequest
    ): Response<AlertResponse>
    
    @DELETE("alerts/{id}")
    suspend fun deleteAlert(
        @Header("Authorization") token: String,
        @Path("id") alertId: String
    ): Response<Unit>
    
    @POST("alerts/{id}/resolve")
    suspend fun resolveAlert(
        @Header("Authorization") token: String,
        @Path("id") alertId: String,
        @Body request: ResolveAlertRequest
    ): Response<AlertResponse>
    
    @POST("alerts/panic")
    suspend fun sendPanicAlert(
        @Header("Authorization") token: String,
        @Body request: PanicAlertRequest
    ): Response<AlertResponse>
    
    @GET("alerts/statistics")
    suspend fun getAlertStatistics(
        @Header("Authorization") token: String,
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<AlertStatisticsResponse>
}
