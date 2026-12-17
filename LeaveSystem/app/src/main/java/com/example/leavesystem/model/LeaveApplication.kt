package com.example.leavesystem.model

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

    var totalHours: Int = 0,

    var decisionRemark: String = "",

    var reviewedBy: String = ""
)
