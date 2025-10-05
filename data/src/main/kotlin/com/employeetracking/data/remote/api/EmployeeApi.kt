package com.employeetracking.data.remote.api

import com.employeetracking.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Employee management API endpoints
 */
interface EmployeeApi {
    
    @GET("employees")
    suspend fun getEmployees(
        @Header("Authorization") token: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50,
        @Query("department") department: String? = null,
        @Query("status") status: String? = null
    ): Response<EmployeeListResponse>
    
    @GET("employees/{id}")
    suspend fun getEmployee(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String
    ): Response<EmployeeResponse>
    
    @POST("employees")
    suspend fun createEmployee(
        @Header("Authorization") token: String,
        @Body request: CreateEmployeeRequest
    ): Response<EmployeeResponse>
    
    @PUT("employees/{id}")
    suspend fun updateEmployee(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Body request: UpdateEmployeeRequest
    ): Response<EmployeeResponse>
    
    @DELETE("employees/{id}")
    suspend fun deleteEmployee(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String
    ): Response<Unit>
    
    @GET("employees/{id}/work-hours")
    suspend fun getWorkHours(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<WorkHoursResponse>
    
    @PUT("employees/{id}/work-hours")
    suspend fun updateWorkHours(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Body request: UpdateWorkHoursRequest
    ): Response<WorkHoursResponse>
    
    @GET("employees/{id}/attendance")
    suspend fun getAttendance(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<AttendanceResponse>
    
    @POST("employees/{id}/attendance/check-in")
    suspend fun checkIn(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Body request: CheckInRequest
    ): Response<AttendanceResponse>
    
    @POST("employees/{id}/attendance/check-out")
    suspend fun checkOut(
        @Header("Authorization") token: String,
        @Path("id") employeeId: String,
        @Body request: CheckOutRequest
    ): Response<AttendanceResponse>
}
