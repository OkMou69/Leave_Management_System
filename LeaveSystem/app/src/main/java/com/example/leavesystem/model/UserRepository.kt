package com.example.leavesystem.model

object UserRepository {

    fun findByUsername(username: String): User? {
        return UserData.users.find {
            it.username.equals(username, ignoreCase = true)
        }
    }

    fun authenticate(username: String, password: String): User? {
        return UserData.users.find {
            it.username == username && it.password == password
        }
    }

    fun deductLeaveBalance(username: String, leaveType: String, hours: Int) {
        val employee = findByUsername(username) ?: return
        when (leaveType) {
            "Annual Leave" -> employee.annualLeaveBalance -= hours
            "Medical Leave" -> employee.medicalLeaveBalance -= hours
            "Emergency Leave" -> employee.emergencyLeaveBalance -= hours
        }
    }

    fun getAllUsers(): List<User> = UserData.users.toList()
}
