package com.example.leavesystem.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leave_applications")
data class LeaveEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeName: String,
    val department: String,
    val leaveType: String,
    val date: String,
    val startTime: String,
    val endTime: String,
    val totalHours: Int,
    val reason: String,
    val status: String,
    val decisionRemark: String = "",
    val reviewedBy: String = ""
)
