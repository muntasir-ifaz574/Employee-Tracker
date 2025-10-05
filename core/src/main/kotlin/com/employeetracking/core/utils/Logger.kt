package com.employeetracking.core.utils

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Logger @Inject constructor() {
    
    private val tag = "EmployeeTracker"
    
    fun d(message: String, tag: String = this.tag) {
        Log.d(tag, message)
    }
    
    fun i(message: String, tag: String = this.tag) {
        Log.i(tag, message)
    }
    
    fun w(message: String, tag: String = this.tag) {
        Log.w(tag, message)
    }
    
    fun e(message: String, throwable: Throwable? = null, tag: String = this.tag) {
        Log.e(tag, message, throwable)
    }
    
    fun v(message: String, tag: String = this.tag) {
        Log.v(tag, message)
    }
}
