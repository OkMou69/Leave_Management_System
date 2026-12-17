package com.example.leavesystem.model

import android.content.Context

object UserRepository {

    private var userDao: UserDao? = null

    fun init(context: Context) {
        if (userDao != null) return
        val dao = AppDatabase.getInstance(context).userDao()
        userDao = dao

        if (dao.countUsers() == 0) {
            dao.insertAll(
                UserData.users.map {
                    UserEntity(
                        username = it.username,
                        password = it.password,
                        department = it.department,
                        role = it.role,
                        annualLeaveBalance = it.annualLeaveBalance,
                        medicalLeaveBalance = it.medicalLeaveBalance,
                        emergencyLeaveBalance = it.emergencyLeaveBalance
                    )
                }
            )
        }
    }

    fun authenticate(username: String, password: String): User? {
        val entity = userDao?.authenticate(username, password) ?: return null
        return User(
            username = entity.username,
            password = entity.password,
            department = entity.department,
            role = entity.role,
            annualLeaveBalance = entity.annualLeaveBalance,
            medicalLeaveBalance = entity.medicalLeaveBalance,
            emergencyLeaveBalance = entity.emergencyLeaveBalance
        )
    }
    fun getUserByUsername(username: String): User? {
        val entity = userDao?.findByUsername(username) ?: return null
        return User(
            username = entity.username,
            password = entity.password,
            department = entity.department,
            role = entity.role,
            annualLeaveBalance = entity.annualLeaveBalance,
            medicalLeaveBalance = entity.medicalLeaveBalance,
            emergencyLeaveBalance = entity.emergencyLeaveBalance
        )
    }
    fun deductLeaveBalance(username: String, leaveType: String, hours: Int) {
        when (leaveType) {
            "Annual Leave" -> userDao?.deductAnnualLeave(username, hours)
            "Medical Leave" -> userDao?.deductMedicalLeave(username, hours)
            "Emergency Leave" -> userDao?.deductEmergencyLeave(username, hours)
        }
    }
}
