package com.example.leavesystem.model

object LeaveRepository {

    fun addLeaveApplication(application: LeaveApplication) {
        LeaveData.leaveApplications.add(application)
    }

    fun getPendingByDepartment(department: String): MutableList<LeaveApplication> {
        return LeaveData.leaveApplications
            .filter { it.status == "Pending" && it.department == department }
            .toMutableList()
    }

    fun getHistoryByDepartment(department: String): List<LeaveApplication> {
        return LeaveData.leaveApplications
            .filter { it.status != "Pending" && it.department == department }
    }

    fun getLeavesByEmployee(employeeName: String): List<LeaveApplication> {
        return LeaveData.leaveApplications
            .filter { it.employeeName.equals(employeeName, ignoreCase = true) }
    }

    fun updateLeaveStatus(
        application: LeaveApplication,
        newStatus: String
    ) {
        application.status = newStatus
    }
}
