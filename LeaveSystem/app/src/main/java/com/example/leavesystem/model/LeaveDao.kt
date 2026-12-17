package com.example.leavesystem.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface LeaveDao {

    @Insert
    fun insert(leave: LeaveEntity)

    @Update
    fun update(leave: LeaveEntity)

    @Query("SELECT * FROM leave_applications WHERE status = 'Pending' AND department = :department")
    fun getPendingByDepartment(department: String): List<LeaveEntity>

    @Query("SELECT * FROM leave_applications WHERE status != 'Pending' AND department = :department")
    fun getHistoryByDepartment(department: String): List<LeaveEntity>

    @Query("SELECT * FROM leave_applications WHERE LOWER(employeeName) = LOWER(:employeeName)")
    fun getLeavesByEmployee(employeeName: String): List<LeaveEntity>

    @Query("UPDATE leave_applications SET status = :newStatus WHERE id = :id")
    fun updateStatus(id: Int, newStatus: String)

    @Query(
        "UPDATE leave_applications " +
            "SET status = :newStatus, decisionRemark = :remark, reviewedBy = :reviewedBy " +
            "WHERE id = :id"
    )
    fun updateDecision(id: Int, newStatus: String, remark: String, reviewedBy: String)
}
