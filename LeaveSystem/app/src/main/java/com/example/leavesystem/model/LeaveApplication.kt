package com.example.leavesystem.model

import java.time.LocalTime
import java.time.Duration

data class LeaveApplication(

    val employeeName: String,

    val department: String,

    val leaveType: String,

    val startDate: String,

    val endDate: String,

    val startTime: String,

    val endTime: String,

    val reason: String,

    var status: String = "Pending",

    var totalHours: Int = 0
)



