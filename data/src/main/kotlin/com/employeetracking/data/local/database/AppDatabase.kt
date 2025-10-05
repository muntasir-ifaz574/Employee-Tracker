package com.employeetracking.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.employeetracking.data.local.dao.LocationDao
import com.employeetracking.data.local.dao.ActivityDao
import com.employeetracking.data.local.dao.AlertDao
import com.employeetracking.data.local.dao.MessageDao
import com.employeetracking.data.local.dao.EmployeeDao
import com.employeetracking.data.local.entities.LocationEntity as LocationDbEntity
import com.employeetracking.data.local.entities.ActivityEntity
import com.employeetracking.data.local.entities.AlertEntity as AlertDbEntity
import com.employeetracking.data.local.entities.MessageEntity
import com.employeetracking.data.local.entities.EmployeeEntity as EmployeeDbEntity

@Database(
    entities = [
        LocationDbEntity::class,
        ActivityEntity::class,
        AlertDbEntity::class,
        MessageEntity::class,
        EmployeeDbEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun locationDao(): LocationDao
    abstract fun activityDao(): ActivityDao
    abstract fun alertDao(): AlertDao
    abstract fun messageDao(): MessageDao
    abstract fun employeeDao(): EmployeeDao
}
