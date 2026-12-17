package com.example.leavesystem.model

data class User(

    val username: String,

    val password: String,

    val department: String,

    val role: String,

    var annualLeaveBalance: Int = 112,

    var medicalLeaveBalance: Int = 112,

    var emergencyLeaveBalance: Int = 24
)
