package com.employeetracking.core.network

import com.employeetracking.core.utils.Logger
import com.employeetracking.data.remote.api.AuthApi
import com.employeetracking.data.remote.api.LocationApi
import com.employeetracking.data.remote.api.EmployeeApi
import com.employeetracking.data.remote.api.AlertApi
import com.employeetracking.data.remote.api.AnalyticsApi
import com.employeetracking.data.remote.dto.*
import com.employeetracking.data.remote.websocket.RealtimeService
import com.employeetracking.data.remote.supabase.SupabaseMessagingClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Example implementation showing how to use the REST API and WebSocket services
 * This demonstrates the complete workflow for common operations
 */
@Singleton
class ApiClientExample @Inject constructor(
    private val authApi: AuthApi,
    private val locationApi: LocationApi,
    private val employeeApi: EmployeeApi,
    private val alertApi: AlertApi,
    private val analyticsApi: AnalyticsApi,
    private val realtimeService: RealtimeService,
    private val messagingClient: SupabaseMessagingClient,
    private val logger: Logger
) {
    
    /**
     * Example: Complete authentication flow
     */
    suspend fun performLogin(email: String, password: String): Flow<Result<String>> = flow {
        try {
            // 1. Login via REST API
            val loginRequest = LoginRequest(email, password)
            val loginResponse = authApi.login(loginRequest)
            
            if (loginResponse.isSuccessful) {
                val response = loginResponse.body()!!
                logger.d("Login successful for user: ${response.user.name}")
                
                // 2. Initialize real-time services
                realtimeService.connect(response.accessToken)
                messagingClient.initialize(
                    url = "your-supabase-url",
                    key = "your-supabase-key"
                )
                
                emit(Result.success(response.accessToken))
            } else {
                emit(Result.failure(Exception("Login failed: ${loginResponse.message()}")))
            }
        } catch (e: Exception) {
            logger.e("Login error", e)
            emit(Result.failure(e))
        }
    }
    
    /**
     * Example: Location tracking with real-time updates
     */
    suspend fun startLocationTracking(userId: String) {
        try {
            // 1. Start WebSocket connection for real-time location updates
            realtimeService.connect("your-websocket-token")
            
            // 2. Listen for location updates from the device
            realtimeService.listenForLocationUpdates().collect { location ->
                // 3. Send location to server via REST API
                val locationRequest = CreateLocationRequest(
                    latitude = location.latitude,
                    longitude = location.longitude,
                    accuracy = location.accuracy,
                    altitude = location.altitude,
                    speed = location.speed,
                    bearing = location.bearing,
                    timestamp = System.currentTimeMillis(),
                    isWorkLocation = location.isWorkLocation
                )
                
                val response = locationApi.createLocation("Bearer token", locationRequest)
                if (response.isSuccessful) {
                    logger.d("Location sent to server: ${location.latitude}, ${location.longitude}")
                }
            }
        } catch (e: Exception) {
            logger.e("Location tracking error", e)
        }
    }
    
    /**
     * Example: Panic alert with real-time notification
     */
    suspend fun sendPanicAlert(userId: String, message: String) {
        try {
            // 1. Send panic alert via REST API
            val panicRequest = PanicAlertRequest(
                message = message,
                location = null, // Would include current location
                emergencyContacts = listOf("emergency1", "emergency2")
            )
            
            val response = alertApi.sendPanicAlert("Bearer token", panicRequest)
            if (response.isSuccessful) {
                logger.d("Panic alert sent via REST API")
            }
            
            // 2. Send real-time panic alert via WebSocket
            realtimeService.sendPanicAlert(userId, message, null)
            
            // 3. Send notification via Supabase messaging
            messagingClient.sendNotification(
                userId = "admin_user_id",
                title = "PANIC ALERT",
                message = "Employee $userId activated panic button: $message",
                type = "EMERGENCY"
            ).collect { result ->
                result.fold(
                    onSuccess = { logger.d("Panic notification sent") },
                    onFailure = { logger.e("Failed to send panic notification", it) }
                )
            }
            
        } catch (e: Exception) {
            logger.e("Panic alert error", e)
        }
    }
    
    /**
     * Example: Employee management operations
     */
    suspend fun manageEmployee() {
        try {
            // 1. Get all employees
            val employeesResponse = employeeApi.getEmployees("Bearer token")
            if (employeesResponse.isSuccessful) {
                val employees = employeesResponse.body()!!
                logger.d("Retrieved ${employees.employees.size} employees")
            }
            
            // 2. Create new employee
            val createRequest = CreateEmployeeRequest(
                name = "John Doe",
                email = "john@example.com",
                phoneNumber = "+1234567890",
                department = "Engineering",
                position = "Developer",
                workStartTime = "09:00",
                workEndTime = "17:00",
                workDays = listOf(1, 2, 3, 4, 5) // Monday to Friday
            )
            
            val createResponse = employeeApi.createEmployee("Bearer token", createRequest)
            if (createResponse.isSuccessful) {
                logger.d("Employee created: ${createResponse.body()?.id}")
            }
            
            // 3. Update employee
            val updateRequest = UpdateEmployeeRequest(
                name = "John Smith",
                department = "Senior Engineering"
            )
            
            val updateResponse = employeeApi.updateEmployee("Bearer token", "employee_id", updateRequest)
            if (updateResponse.isSuccessful) {
                logger.d("Employee updated successfully")
            }
            
        } catch (e: Exception) {
            logger.e("Employee management error", e)
        }
    }
    
    /**
     * Example: Analytics and reporting
     */
    suspend fun generateAnalyticsReport(userId: String, startDate: String, endDate: String) {
        try {
            // 1. Get dashboard data
            val dashboardResponse = analyticsApi.getDashboardData("Bearer token", userId, startDate, endDate)
            if (dashboardResponse.isSuccessful) {
                val dashboard = dashboardResponse.body()!!
                logger.d("Dashboard data: ${dashboard.summary.totalEmployees} employees")
            }
            
            // 2. Get location analytics
            val locationAnalytics = analyticsApi.getLocationAnalytics("Bearer token", userId, startDate, endDate)
            if (locationAnalytics.isSuccessful) {
                val analytics = locationAnalytics.body()!!
                logger.d("Location analytics: ${analytics.totalLocations} total locations")
            }
            
            // 3. Generate report
            val reportResponse = analyticsApi.generateReport(
                "Bearer token",
                reportType = "comprehensive",
                userId = userId,
                startDate = startDate,
                endDate = endDate,
                format = "pdf"
            )
            
            if (reportResponse.isSuccessful) {
                val report = reportResponse.body()!!
                logger.d("Report generated: ${report.downloadUrl}")
            }
            
        } catch (e: Exception) {
            logger.e("Analytics error", e)
        }
    }
    
    /**
     * Example: Real-time messaging
     */
    suspend fun setupMessaging() {
        try {
            // 1. Initialize Supabase messaging
            messagingClient.initialize("your-supabase-url", "your-supabase-key")
            
            // 2. Send a message
            messagingClient.sendMessage("recipient_id", "Hello from employee tracker!", "TEXT")
                .collect { result ->
                    result.fold(
                        onSuccess = { message ->
                            logger.d("Message sent: ${message.content}")
                        },
                        onFailure = { error ->
                            logger.e("Failed to send message", error)
                        }
                    )
                }
            
            // 3. Listen for incoming messages
            messagingClient.subscribeToMessages().collect { message ->
                logger.d("Received message: ${message.content}")
            }
            
            // 4. Listen for notifications
            messagingClient.subscribeToNotifications().collect { notification ->
                logger.d("Received notification: ${notification.title} - ${notification.message}")
            }
            
        } catch (e: Exception) {
            logger.e("Messaging setup error", e)
        }
    }
    
    /**
     * Example: Complete workflow - Employee check-in with location tracking
     */
    suspend fun employeeCheckIn(userId: String, location: com.employeetracking.domain.entities.LocationEntity) {
        try {
            // 1. Send location update via WebSocket (real-time)
            realtimeService.sendLocationUpdate(location)
            
            // 2. Create attendance record via REST API
            val checkInRequest = CheckInRequest(
                location = com.employeetracking.data.remote.dto.LocationDto(
                    latitude = location.latitude,
                    longitude = location.longitude,
                    accuracy = location.accuracy,
                    address = null
                ),
                timestamp = System.currentTimeMillis()
            )
            
            val checkInResponse = employeeApi.checkIn("Bearer token", userId, checkInRequest)
            if (checkInResponse.isSuccessful) {
                logger.d("Employee checked in successfully")
            }
            
            // 3. Send notification to admin
            messagingClient.sendNotification(
                userId = "admin_user_id",
                title = "Employee Check-in",
                message = "Employee $userId has checked in at ${location.latitude}, ${location.longitude}",
                type = "ATTENDANCE"
            ).collect { result ->
                result.fold(
                    onSuccess = { logger.d("Check-in notification sent") },
                    onFailure = { logger.e("Failed to send check-in notification", it) }
                )
            }
            
        } catch (e: Exception) {
            logger.e("Check-in error", e)
        }
    }
}
