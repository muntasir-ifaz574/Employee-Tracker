package com.employeetracking.data.remote.websocket

import com.employeetracking.core.network.WebSocketClient
import com.employeetracking.core.network.WebSocketMessage
import com.employeetracking.core.utils.Logger
import com.employeetracking.domain.entities.LocationEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Real-time service for WebSocket communication
 * Handles location updates, alerts, and other real-time events
 */
@Singleton
class RealtimeService @Inject constructor(
    private val webSocketClient: WebSocketClient,
    private val logger: Logger
) {
    
    private val json = Json { ignoreUnknownKeys = true }
    
    /**
     * Connects to real-time service
     */
    suspend fun connect(token: String) {
        val url = "wss://your-websocket-url.com/ws?token=$token"
        webSocketClient.connect(url)
    }
    
    /**
     * Disconnects from real-time service
     */
    suspend fun disconnect() {
        webSocketClient.disconnect()
    }
    
    /**
     * Sends location update to server
     */
    suspend fun sendLocationUpdate(location: LocationEntity): Boolean {
        val message = LocationUpdateMessage(
            type = "location_update",
            userId = location.userId,
            latitude = location.latitude,
            longitude = location.longitude,
            accuracy = location.accuracy,
            altitude = location.altitude,
            speed = location.speed,
            bearing = location.bearing,
            timestamp = location.timestamp.toString(),
            isWorkLocation = location.isWorkLocation
        )
        
        return webSocketClient.sendMessage(json.encodeToString(LocationUpdateMessage.serializer(), message))
    }
    
    /**
     * Sends panic alert to server
     */
    suspend fun sendPanicAlert(userId: String, message: String, location: LocationEntity?): Boolean {
        val panicMessage = PanicAlertMessage(
            type = "panic_alert",
            userId = userId,
            message = message,
            location = location?.let {
                LocationData(
                    latitude = it.latitude,
                    longitude = it.longitude,
                    accuracy = it.accuracy,
                    timestamp = it.timestamp.toString()
                )
            }
        )
        
        return webSocketClient.sendMessage(json.encodeToString(PanicAlertMessage.serializer(), panicMessage))
    }
    
    /**
     * Sends geofence event to server
     */
    suspend fun sendGeofenceEvent(
        userId: String,
        geofenceId: String,
        eventType: String,
        location: LocationEntity
    ): Boolean {
        val geofenceMessage = GeofenceEventMessage(
            type = "geofence_event",
            userId = userId,
            geofenceId = geofenceId,
            eventType = eventType,
            location = LocationData(
                latitude = location.latitude,
                longitude = location.longitude,
                accuracy = location.accuracy,
                timestamp = location.timestamp.toString()
            )
        )
        
        return webSocketClient.sendMessage(json.encodeToString(GeofenceEventMessage.serializer(), geofenceMessage))
    }
    
    /**
     * Listens for location updates from server
     */
    fun listenForLocationUpdates(): Flow<LocationEntity> {
        return webSocketClient.messages
            .filter { it is WebSocketMessage.Text }
            .map { it as WebSocketMessage.Text }
            .map { json.decodeFromString<JsonObject>(it.content) }
            .filter { it["type"]?.jsonPrimitive?.content == "location_update" }
            .map { parseLocationUpdate(it) }
    }
    
    /**
     * Listens for alerts from server
     */
    fun listenForAlerts(): Flow<AlertMessage> {
        return webSocketClient.messages
            .filter { it is WebSocketMessage.Text }
            .map { it as WebSocketMessage.Text }
            .map { json.decodeFromString<JsonObject>(it.content) }
            .filter { it["type"]?.jsonPrimitive?.content == "alert" }
            .map { parseAlertMessage(it) }
    }
    
    /**
     * Listens for work hours notifications
     */
    fun listenForWorkHoursNotifications(): Flow<WorkHoursNotification> {
        return webSocketClient.messages
            .filter { it is WebSocketMessage.Text }
            .map { it as WebSocketMessage.Text }
            .map { json.decodeFromString<JsonObject>(it.content) }
            .filter { it["type"]?.jsonPrimitive?.content == "work_hours_notification" }
            .map { parseWorkHoursNotification(it) }
    }
    
    /**
     * Listens for system notifications
     */
    fun listenForSystemNotifications(): Flow<SystemNotification> {
        return webSocketClient.messages
            .filter { it is WebSocketMessage.Text }
            .map { it as WebSocketMessage.Text }
            .map { json.decodeFromString<JsonObject>(it.content) }
            .filter { it["type"]?.jsonPrimitive?.content == "system_notification" }
            .map { parseSystemNotification(it) }
    }
    
    /**
     * Checks if WebSocket is connected
     */
    fun isConnected(): Boolean = webSocketClient.isConnected()
    
    // Private helper methods
    private fun parseLocationUpdate(json: JsonObject): LocationEntity {
        return LocationEntity(
            id = json["id"]?.jsonPrimitive?.content ?: "",
            latitude = json["latitude"]?.jsonPrimitive?.content?.toDouble() ?: 0.0,
            longitude = json["longitude"]?.jsonPrimitive?.content?.toDouble() ?: 0.0,
            accuracy = json["accuracy"]?.jsonPrimitive?.content?.toFloat() ?: 0f,
            altitude = json["altitude"]?.jsonPrimitive?.content?.toDoubleOrNull(),
            speed = json["speed"]?.jsonPrimitive?.content?.toFloatOrNull(),
            bearing = json["bearing"]?.jsonPrimitive?.content?.toFloatOrNull(),
            timestamp = java.time.LocalDateTime.parse(json["timestamp"]?.jsonPrimitive?.content ?: ""),
            userId = json["userId"]?.jsonPrimitive?.content ?: "",
            isWorkLocation = json["isWorkLocation"]?.jsonPrimitive?.content?.toBoolean() ?: false
        )
    }
    
    private fun parseAlertMessage(json: JsonObject): AlertMessage {
        return AlertMessage(
            id = json["id"]?.jsonPrimitive?.content ?: "",
            type = json["alertType"]?.jsonPrimitive?.content ?: "",
            message = json["message"]?.jsonPrimitive?.content ?: "",
            priority = json["priority"]?.jsonPrimitive?.content ?: "MEDIUM",
            timestamp = json["timestamp"]?.jsonPrimitive?.content?.toLongOrNull() ?: 0L
        )
    }
    
    private fun parseWorkHoursNotification(json: JsonObject): WorkHoursNotification {
        return WorkHoursNotification(
            type = json["notificationType"]?.jsonPrimitive?.content ?: "",
            message = json["message"]?.jsonPrimitive?.content ?: "",
            timestamp = json["timestamp"]?.jsonPrimitive?.content?.toLongOrNull() ?: 0L
        )
    }
    
    private fun parseSystemNotification(json: JsonObject): SystemNotification {
        return SystemNotification(
            type = json["notificationType"]?.jsonPrimitive?.content ?: "",
            title = json["title"]?.jsonPrimitive?.content ?: "",
            message = json["message"]?.jsonPrimitive?.content ?: "",
            timestamp = json["timestamp"]?.jsonPrimitive?.content?.toLongOrNull() ?: 0L
        )
    }
}

// WebSocket message data classes
@kotlinx.serialization.Serializable
data class LocationUpdateMessage(
    val type: String,
    val userId: String,
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val altitude: Double?,
    val speed: Float?,
    val bearing: Float?,
    val timestamp: String,
    val isWorkLocation: Boolean
)

@kotlinx.serialization.Serializable
data class PanicAlertMessage(
    val type: String,
    val userId: String,
    val message: String,
    val location: LocationData?
)

@kotlinx.serialization.Serializable
data class GeofenceEventMessage(
    val type: String,
    val userId: String,
    val geofenceId: String,
    val eventType: String,
    val location: LocationData
)

@kotlinx.serialization.Serializable
data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val timestamp: String
)

data class AlertMessage(
    val id: String,
    val type: String,
    val message: String,
    val priority: String,
    val timestamp: Long
)

data class WorkHoursNotification(
    val type: String,
    val message: String,
    val timestamp: Long
)

data class SystemNotification(
    val type: String,
    val title: String,
    val message: String,
    val timestamp: Long
)
