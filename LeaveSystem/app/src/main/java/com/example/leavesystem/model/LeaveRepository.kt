package com.example.leavesystem.model

import android.content.Context

object LeaveRepository {

    private var leaveDao: LeaveDao? = null

    fun init(context: Context) {
        if (leaveDao == null) {
            leaveDao = AppDatabase.getInstance(context).leaveDao()
        }
    }

    fun addLeaveApplication(application: LeaveApplication) {
        leaveDao?.insert(
            LeaveEntity(
                employeeName = application.employeeName,
                department = application.department,
                leaveType = application.leaveType,
                date = application.date,
                startTime = application.startTime,
                endTime = application.endTime,
                totalHours = application.totalHours,
                reason = application.reason,
                status = application.status
            )
        )
    }

    fun updateLeaveStatus(id: Int, newStatus: String) {
        leaveDao?.updateStatus(id, newStatus)
    }
}
