package com.employeetracking.core.utils

object Constants {
    
    // API Configuration
    const val API_BASE_URL = "https://your-api-base-url.com/api/"
    const val WEBSOCKET_URL = "wss://your-websocket-url.com/ws"
    
    // Work Hours
    const val DEFAULT_WORK_START_HOUR = 9
    const val DEFAULT_WORK_END_HOUR = 17
    const val DEFAULT_WORK_START_MINUTE = 0
    const val DEFAULT_WORK_END_MINUTE = 0
    
    // Location Tracking
    const val LOCATION_UPDATE_INTERVAL = 30000L // 30 seconds
    const val LOCATION_FASTEST_INTERVAL = 15000L // 15 seconds
    const val LOCATION_MIN_DISTANCE = 10f // 10 meters
    
    // Geofencing
    const val GEOFENCE_RADIUS = 100f // 100 meters
    const val GEOFENCE_EXPIRATION_DURATION = 24 * 60 * 60 * 1000L // 24 hours
    
    // Database
    const val DATABASE_NAME = "employee_tracker_db"
    const val DATABASE_VERSION = 1
    
    // SharedPreferences
    const val PREFS_NAME = "employee_tracker_prefs"
    const val PREFS_JWT_TOKEN = "jwt_token"
    const val PREFS_REFRESH_TOKEN = "refresh_token"
    const val PREFS_USER_ID = "user_id"
    const val PREFS_IS_LOGGED_IN = "is_logged_in"
    
    // Notification
    const val NOTIFICATION_CHANNEL_ID = "employee_tracking_channel"
    const val NOTIFICATION_ID_LOCATION = 1001
    const val NOTIFICATION_ID_ALERT = 1002
    
    // Permissions
    const val LOCATION_PERMISSION_REQUEST_CODE = 100
    const val CAMERA_PERMISSION_REQUEST_CODE = 101
    const val STORAGE_PERMISSION_REQUEST_CODE = 102
    const val PHONE_PERMISSION_REQUEST_CODE = 103
    const val ACCESSIBILITY_PERMISSION_REQUEST_CODE = 104
    
    // Encryption
    const val ENCRYPTION_ALGORITHM = "AES"
    const val ENCRYPTION_TRANSFORMATION = "AES/GCM/NoPadding"
    const val ENCRYPTION_KEY_LENGTH = 256
}
