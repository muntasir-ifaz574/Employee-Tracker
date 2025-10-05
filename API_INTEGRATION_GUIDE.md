# API Integration Guide - Employee Tracker

This guide provides comprehensive documentation for the REST API and WebSocket integration in the Employee Tracker application.

## Architecture Overview

The application uses a hybrid approach for backend communication:

- **REST APIs**: For all CRUD operations, authentication, and data management
- **WebSocket**: For real-time communication (location updates, alerts, notifications)
- **Supabase**: Only for messaging and chat functionality

## REST API Structure

### Base Configuration

All REST APIs follow a consistent pattern with the following base URL:
```
https://your-api-base-url.com/api/
```

### Authentication

All API requests (except login/register) require a Bearer token in the Authorization header:
```
Authorization: Bearer <jwt_token>
```

### Common Response Format

All API responses follow this structure:
```json
{
  "data": <response_data>,
  "message": "Success message",
  "status": "success",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### Error Response Format

```json
{
  "error": {
    "code": "ERROR_CODE",
    "message": "Error description",
    "details": "Additional error details"
  },
  "status": "error",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## API Endpoints

### 1. Authentication API (`AuthApi`)

#### Login
```kotlin
POST /auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}

Response:
{
  "accessToken": "jwt_token_here",
  "refreshToken": "refresh_token_here",
  "user": {
    "id": "user_id",
    "name": "John Doe",
    "email": "user@example.com",
    "phoneNumber": "+1234567890",
    "department": "Engineering",
    "position": "Developer",
    "workStartTime": "09:00",
    "workEndTime": "17:00",
    "workDays": [1, 2, 3, 4, 5],
    "isActive": true
  },
  "expiresIn": 3600
}
```

#### Register
```kotlin
POST /auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "user@example.com",
  "password": "password123",
  "phoneNumber": "+1234567890",
  "department": "Engineering",
  "position": "Developer"
}
```

#### Refresh Token
```kotlin
POST /auth/refresh
Content-Type: application/json

{
  "refreshToken": "refresh_token_here"
}
```

#### Logout
```kotlin
POST /auth/logout
Authorization: Bearer <jwt_token>
```

### 2. Location API (`LocationApi`)

#### Create Location
```kotlin
POST /locations
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "latitude": 40.7128,
  "longitude": -74.0060,
  "accuracy": 10.5,
  "altitude": 100.0,
  "speed": 5.2,
  "bearing": 45.0,
  "timestamp": 1640995200000,
  "isWorkLocation": true
}
```

#### Get Locations
```kotlin
GET /locations?userId=user_id&startDate=2024-01-01&endDate=2024-01-31&page=1&limit=50
Authorization: Bearer <jwt_token>
```

#### Bulk Location Upload
```kotlin
POST /locations/bulk
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "locations": [
    {
      "latitude": 40.7128,
      "longitude": -74.0060,
      "accuracy": 10.5,
      "timestamp": 1640995200000,
      "isWorkLocation": true
    },
    {
      "latitude": 40.7130,
      "longitude": -74.0062,
      "accuracy": 8.2,
      "timestamp": 1640995260000,
      "isWorkLocation": false
    }
  ]
}
```

#### Geofence Management
```kotlin
POST /locations/geofences
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "name": "Office Location",
  "latitude": 40.7128,
  "longitude": -74.0060,
  "radius": 100.0,
  "type": "WORK",
  "isActive": true
}
```

### 3. Employee API (`EmployeeApi`)

#### Get Employees
```kotlin
GET /employees?page=1&limit=50&department=Engineering&status=active
Authorization: Bearer <jwt_token>
```

#### Create Employee
```kotlin
POST /employees
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "name": "Jane Smith",
  "email": "jane@example.com",
  "phoneNumber": "+1234567890",
  "department": "Engineering",
  "position": "Senior Developer",
  "workStartTime": "09:00",
  "workEndTime": "17:00",
  "workDays": [1, 2, 3, 4, 5]
}
```

#### Check In/Out
```kotlin
POST /employees/{id}/attendance/check-in
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "location": {
    "latitude": 40.7128,
    "longitude": -74.0060,
    "accuracy": 10.5,
    "address": "123 Main St, New York, NY"
  },
  "timestamp": 1640995200000
}
```

### 4. Alert API (`AlertApi`)

#### Send Panic Alert
```kotlin
POST /alerts/panic
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "message": "Emergency situation!",
  "location": {
    "latitude": 40.7128,
    "longitude": -74.0060,
    "accuracy": 10.5,
    "timestamp": "2024-01-01T12:00:00Z"
  },
  "emergencyContacts": ["contact1", "contact2"]
}
```

#### Get Alerts
```kotlin
GET /alerts?userId=user_id&type=PANIC_BUTTON&status=pending&startDate=2024-01-01&endDate=2024-01-31
Authorization: Bearer <jwt_token>
```

#### Resolve Alert
```kotlin
POST /alerts/{id}/resolve
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "resolution": "Alert resolved by security team",
  "resolvedBy": "admin_user_id"
}
```

### 5. Analytics API (`AnalyticsApi`)

#### Dashboard Data
```kotlin
GET /analytics/dashboard?userId=user_id&startDate=2024-01-01&endDate=2024-01-31
Authorization: Bearer <jwt_token>
```

#### Location Analytics
```kotlin
GET /analytics/location?userId=user_id&startDate=2024-01-01&endDate=2024-01-31&groupBy=day
Authorization: Bearer <jwt_token>
```

#### Generate Report
```kotlin
GET /analytics/reports?type=comprehensive&userId=user_id&startDate=2024-01-01&endDate=2024-01-31&format=pdf
Authorization: Bearer <jwt_token>
```

## WebSocket Integration

### Connection

```kotlin
// Connect to WebSocket
realtimeService.connect("wss://your-websocket-url.com/ws?token=jwt_token")

// Check connection status
if (realtimeService.isConnected()) {
    // WebSocket is connected
}
```

### Real-time Location Updates

```kotlin
// Send location update
realtimeService.sendLocationUpdate(locationEntity)

// Listen for location updates from server
realtimeService.listenForLocationUpdates().collect { location ->
    // Handle location update
    println("Received location: ${location.latitude}, ${location.longitude}")
}
```

### Panic Alerts

```kotlin
// Send panic alert
realtimeService.sendPanicAlert(
    userId = "user_id",
    message = "Emergency!",
    location = currentLocation
)

// Listen for panic alerts
realtimeService.listenForAlerts().collect { alert ->
    when (alert.type) {
        "panic_alert" -> {
            // Handle panic alert
            showEmergencyNotification(alert.message)
        }
    }
}
```

### Geofence Events

```kotlin
// Send geofence event
realtimeService.sendGeofenceEvent(
    userId = "user_id",
    geofenceId = "geofence_id",
    eventType = "ENTER", // or "EXIT"
    location = currentLocation
)
```

### Work Hours Notifications

```kotlin
// Listen for work hours notifications
realtimeService.listenForWorkHoursNotifications().collect { notification ->
    when (notification.type) {
        "work_start" -> showWorkStartNotification()
        "work_end" -> showWorkEndNotification()
        "break_time" -> showBreakNotification()
    }
}
```

### System Notifications

```kotlin
// Listen for system notifications
realtimeService.listenForSystemNotifications().collect { notification ->
    showSystemNotification(
        title = notification.title,
        message = notification.message
    )
}
```

## Supabase Messaging Integration

### Initialization

```kotlin
// Initialize Supabase messaging client
messagingClient.initialize(
    url = "https://your-project.supabase.co",
    key = "your-supabase-anon-key"
)
```

### Send Messages

```kotlin
// Send text message
messagingClient.sendMessage(
    recipientId = "recipient_user_id",
    content = "Hello from employee tracker!",
    messageType = "TEXT"
).collect { result ->
    result.fold(
        onSuccess = { message ->
            println("Message sent: ${message.content}")
        },
        onFailure = { error ->
            println("Failed to send message: ${error.message}")
        }
    )
}
```

### Listen for Messages

```kotlin
// Subscribe to real-time messages
messagingClient.subscribeToMessages().collect { message ->
    println("Received message: ${message.content}")
    // Handle incoming message
}
```

### Notifications

```kotlin
// Send notification
messagingClient.sendNotification(
    userId = "target_user_id",
    title = "Alert Notification",
    message = "Employee activated panic button",
    type = "EMERGENCY"
)

// Listen for notifications
messagingClient.subscribeToNotifications().collect { notification ->
    showNotification(
        title = notification.title,
        message = notification.message,
        type = notification.type
    )
}
```

## Usage Examples

### Complete Authentication Flow

```kotlin
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val realtimeService: RealtimeService,
    private val messagingClient: SupabaseMessagingClient
) : BaseViewModel<AuthUiState, AuthUiEvent>() {
    
    override suspend fun handleEventInternal(event: AuthUiEvent) {
        when (event) {
            is AuthUiEvent.Login -> {
                val result = authRepository.login(event.email, event.password)
                result.fold(
                    onSuccess = { employee ->
                        // Initialize real-time services
                        realtimeService.connect("wss://your-websocket-url.com/ws?token=${getToken()}")
                        messagingClient.initialize("supabase-url", "supabase-key")
                        
                        updateState { copy(isLoggedIn = true, user = employee) }
                    },
                    onFailure = { error ->
                        updateState { copy(error = error.message) }
                    }
                )
            }
        }
    }
}
```

### Location Tracking with Real-time Updates

```kotlin
class LocationViewModel @Inject constructor(
    private val locationRepository: LocationRepository,
    private val realtimeService: RealtimeService
) : BaseViewModel<LocationUiState, LocationUiEvent>() {
    
    fun startLocationTracking() {
        viewModelScope.launch {
            // Start listening for location updates
            realtimeService.listenForLocationUpdates().collect { location ->
                // Save to local database
                locationRepository.saveLocation(location)
                
                // Update UI
                updateState { copy(currentLocation = location) }
            }
        }
    }
    
    fun sendLocationUpdate(location: LocationEntity) {
        viewModelScope.launch {
            // Send via WebSocket for real-time updates
            realtimeService.sendLocationUpdate(location)
            
            // Also save via REST API for persistence
            locationRepository.saveLocation(location)
        }
    }
}
```

### Panic Alert Implementation

```kotlin
class SafetyViewModel @Inject constructor(
    private val alertRepository: AlertRepository,
    private val realtimeService: RealtimeService,
    private val messagingClient: SupabaseMessagingClient
) : BaseViewModel<SafetyUiState, SafetyUiEvent>() {
    
    fun sendPanicAlert(message: String) {
        viewModelScope.launch {
            val currentLocation = getCurrentLocation()
            
            // Send via REST API
            alertRepository.sendPanicAlert(
                userId = getCurrentUserId(),
                message = message,
                location = currentLocation
            )
            
            // Send via WebSocket for immediate notification
            realtimeService.sendPanicAlert(
                userId = getCurrentUserId(),
                message = message,
                location = currentLocation
            )
            
            // Send notification to admin
            messagingClient.sendNotification(
                userId = "admin_user_id",
                title = "PANIC ALERT",
                message = "Employee ${getCurrentUserId()} activated panic button: $message",
                type = "EMERGENCY"
            )
        }
    }
}
```

## Error Handling

### Network Errors

```kotlin
// Handle network errors in repositories
override suspend fun login(email: String, password: String): Result<EmployeeEntity> {
    return try {
        val response = authApi.login(LoginRequest(email, password))
        if (response.isSuccessful) {
            Result.success(processLoginResponse(response.body()!!))
        } else {
            Result.failure(ApiException("Login failed: ${response.message()}"))
        }
    } catch (e: IOException) {
        Result.failure(NetworkException("Network error: ${e.message}"))
    } catch (e: Exception) {
        Result.failure(UnknownException("Unexpected error: ${e.message}"))
    }
}
```

### WebSocket Connection Errors

```kotlin
// Handle WebSocket connection errors
realtimeService.connectionState.collect { state ->
    when (state) {
        is ConnectionState.Connected -> {
            // Connection established
            showConnectionStatus("Connected")
        }
        is ConnectionState.Disconnected -> {
            // Connection lost
            showConnectionStatus("Disconnected: ${state.reason}")
            // Attempt reconnection
            attemptReconnection()
        }
        is ConnectionState.Connecting -> {
            showConnectionStatus("Connecting...")
        }
    }
}
```

## Best Practices

### 1. Token Management
- Always check token expiration before API calls
- Implement automatic token refresh
- Store tokens securely using encrypted preferences

### 2. Offline Support
- Cache data locally using Room database
- Implement sync when connection is restored
- Show offline indicators in UI

### 3. Real-time Updates
- Use WebSocket for time-sensitive data (location, alerts)
- Use REST API for data persistence
- Implement reconnection logic for WebSocket

### 4. Error Handling
- Implement retry logic for failed requests
- Show user-friendly error messages
- Log errors for debugging

### 5. Performance
- Use pagination for large data sets
- Implement data compression for WebSocket messages
- Cache frequently accessed data

## Configuration

### API Base URLs
Update the following in `Constants.kt`:

```kotlin
object Constants {
    const val API_BASE_URL = "https://your-api-base-url.com/api/"
    const val WEBSOCKET_URL = "wss://your-websocket-url.com/ws"
    const val SUPABASE_URL = "https://your-project.supabase.co"
    const val SUPABASE_KEY = "your-supabase-anon-key"
}
```

### Environment Configuration
Create different configurations for development, staging, and production:

```kotlin
// Development
const val DEV_API_BASE_URL = "https://dev-api.yourapp.com/api/"
const val DEV_WEBSOCKET_URL = "wss://dev-ws.yourapp.com/ws"

// Production
const val PROD_API_BASE_URL = "https://api.yourapp.com/api/"
const val PROD_WEBSOCKET_URL = "wss://ws.yourapp.com/ws"
```

## Testing

### Unit Tests
```kotlin
@Test
fun `login should return success when credentials are valid`() = runTest {
    // Given
    val email = "test@example.com"
    val password = "password123"
    val expectedUser = EmployeeEntity(...)
    
    // When
    val result = authRepository.login(email, password)
    
    // Then
    assertTrue(result.isSuccess)
    assertEquals(expectedUser, result.getOrNull())
}
```

### Integration Tests
```kotlin
@Test
fun `WebSocket should receive location updates`() = runTest {
    // Given
    val location = LocationEntity(...)
    
    // When
    realtimeService.sendLocationUpdate(location)
    
    // Then
    val receivedLocation = realtimeService.listenForLocationUpdates().first()
    assertEquals(location, receivedLocation)
}
```

## Security Considerations

1. **Token Security**: Store JWT tokens in encrypted storage
2. **Certificate Pinning**: Implement SSL certificate pinning for API calls
3. **Data Encryption**: Encrypt sensitive data before transmission
4. **Input Validation**: Validate all user inputs before sending to API
5. **Rate Limiting**: Implement rate limiting for API calls

## Monitoring and Logging

```kotlin
// Log API calls
logger.d("API Request: ${request.method} ${request.url}")
logger.d("API Response: ${response.code} ${response.message}")

// Log WebSocket events
logger.d("WebSocket connected")
logger.d("WebSocket message received: $message")

// Log errors
logger.e("API Error: ${error.message}", error)
logger.e("WebSocket Error: ${error.message}", error)
```

This comprehensive guide provides everything needed to implement and use the REST API and WebSocket integration in the Employee Tracker application.

