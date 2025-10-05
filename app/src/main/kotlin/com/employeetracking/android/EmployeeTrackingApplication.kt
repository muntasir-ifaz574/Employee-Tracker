package com.employeetracking.android

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class EmployeeTrackingApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Initialize any global components here
    }
}
