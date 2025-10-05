package com.employeetracking.data.remote.api

import com.employeetracking.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Analytics and reporting API endpoints
 */
interface AnalyticsApi {
    
    @GET("analytics/dashboard")
    suspend fun getDashboardData(
        @Header("Authorization") token: String,
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<DashboardResponse>
    
    @GET("analytics/location")
    suspend fun getLocationAnalytics(
        @Header("Authorization") token: String,
        @Query("userId") userId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String,
        @Query("groupBy") groupBy: String = "day"
    ): Response<LocationAnalyticsResponse>
    
    @GET("analytics/attendance")
    suspend fun getAttendanceAnalytics(
        @Header("Authorization") token: String,
        @Query("userId") userId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<AttendanceAnalyticsResponse>
    
    @GET("analytics/productivity")
    suspend fun getProductivityAnalytics(
        @Header("Authorization") token: String,
        @Query("userId") userId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<ProductivityAnalyticsResponse>
    
    @GET("analytics/reports")
    suspend fun generateReport(
        @Header("Authorization") token: String,
        @Query("type") reportType: String,
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String,
        @Query("format") format: String = "json"
    ): Response<ReportResponse>
    
    @GET("analytics/export")
    suspend fun exportData(
        @Header("Authorization") token: String,
        @Query("type") dataType: String,
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String,
        @Query("format") format: String = "csv"
    ): Response<ExportResponse>
}
