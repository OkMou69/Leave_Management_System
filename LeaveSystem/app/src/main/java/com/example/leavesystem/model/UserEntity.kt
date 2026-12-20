package com.example.leavesystem.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val username: String,
    val password: String,
    val department: String,
    val role: String,
    val annualLeaveBalance: Int = 112,
    val medicalLeaveBalance: Int = 112,
    val emergencyLeaveBalance: Int = 24
)
