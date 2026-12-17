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
                status = application.status,
                decisionRemark = application.decisionRemark,
                reviewedBy = application.reviewedBy
            )
        )
    }

    fun getLeavesByEmployee(employeeName: String): List<LeaveApplication> {
        val entities = leaveDao?.getLeavesByEmployee(employeeName) ?: return emptyList()
        return entities.map { it.toModel() }
    }

    fun getPendingByDepartment(department: String): MutableList<LeaveApplication> {
        val entities = leaveDao?.getPendingByDepartment(department) ?: return mutableListOf()
        return entities.map { it.toModel() }.toMutableList()
    }

    fun getHistoryByDepartment(department: String): List<LeaveApplication> {
        val entities = leaveDao?.getHistoryByDepartment(department) ?: return emptyList()
        return entities.map { it.toModel() }
    }

    fun updateLeaveStatus(id: Int, newStatus: String) {
        leaveDao?.updateStatus(id, newStatus)
    }

    fun updateLeaveStatus(
        leave: LeaveApplication,
        newStatus: String,
        remark: String = "",
        reviewedBy: String = ""
    ) {
        leave.status = newStatus
        leave.decisionRemark = remark
        leave.reviewedBy = reviewedBy
        if (leave.id != 0) {
            leaveDao?.updateDecision(leave.id, newStatus, remark, reviewedBy)
        }
    }

    private fun LeaveEntity.toModel(): LeaveApplication {
        return LeaveApplication(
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
            id = id,
            decisionRemark = decisionRemark,
            reviewedBy = reviewedBy
        )
    }
}
