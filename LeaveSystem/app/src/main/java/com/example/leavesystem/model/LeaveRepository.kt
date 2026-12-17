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
                date = application.startDate,
                startTime = application.startTime,
                endTime = application.endTime,
                totalHours = application.totalHours,
                reason = application.reason,
                status = application.status
            )
        )
    }

    fun getLeavesByEmployee(employeeName: String): List<LeaveApplication> {
        return leaveDao?.getLeavesByEmployee(employeeName)?.map { it.toModel() } ?: emptyList()
    }

    fun getPendingByDepartment(department: String): MutableList<LeaveApplication> {
        return leaveDao?.getPendingByDepartment(department)?.map { it.toModel() }?.toMutableList()
            ?: mutableListOf()
    }

    fun getHistoryByDepartment(department: String): List<LeaveApplication> {
        return leaveDao?.getHistoryByDepartment(department)?.map { it.toModel() } ?: emptyList()
    }

    fun updateLeaveStatus(id: Int, newStatus: String) {
        leaveDao?.updateStatus(id, newStatus)
    }

    fun updateLeaveStatus(leave: LeaveApplication, newStatus: String) {
        leave.status = newStatus
        if (leave.id != 0) {
            leaveDao?.updateStatus(leave.id, newStatus)
        }
    }

    private fun LeaveEntity.toModel(): LeaveApplication = LeaveApplication(
        employeeName = employeeName,
        department = department,
        leaveType = leaveType,
        startDate = date,
        endDate = date,
        startTime = startTime,
        endTime = endTime,
        reason = reason,
        status = status,
        totalHours = totalHours,
        id = id
    )
}
