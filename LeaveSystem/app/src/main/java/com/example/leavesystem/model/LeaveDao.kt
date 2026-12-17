package com.example.leavesystem.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface LeaveDao {

    @Insert
    fun insert(leave: LeaveEntity)

    @Query("SELECT * FROM leave_applications WHERE status = 'Pending' AND department = :department")
    fun getPendingByDepartment(department: String): List<LeaveEntity>

    @Query("SELECT * FROM leave_applications WHERE status != 'Pending' AND department = :department")
    fun getHistoryByDepartment(department: String): List<LeaveEntity>

    @Query("SELECT * FROM leave_applications WHERE LOWER(employeeName) = LOWER(:employeeName)")
    fun getLeavesByEmployee(employeeName: String): List<LeaveEntity>

    @Query("UPDATE leave_applications SET status = :newStatus WHERE id = :id")
    fun updateStatus(id: Int, newStatus: String)
}
