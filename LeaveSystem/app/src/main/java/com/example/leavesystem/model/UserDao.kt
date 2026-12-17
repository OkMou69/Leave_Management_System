package com.example.leavesystem.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertAll(users: List<UserEntity>)

    @Query("SELECT * FROM users WHERE LOWER(username) = LOWER(:username) LIMIT 1")
    fun findByUsername(username: String): UserEntity?

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    fun authenticate(username: String, password: String): UserEntity?

    @Query("SELECT COUNT(*) FROM users")
    fun countUsers(): Int

    @Query("UPDATE users SET annualLeaveBalance = annualLeaveBalance - :hours WHERE LOWER(username) = LOWER(:username)")
    fun deductAnnualLeave(username: String, hours: Int)

    @Query("UPDATE users SET medicalLeaveBalance = medicalLeaveBalance - :hours WHERE LOWER(username) = LOWER(:username)")
    fun deductMedicalLeave(username: String, hours: Int)

    @Query("UPDATE users SET emergencyLeaveBalance = emergencyLeaveBalance - :hours WHERE LOWER(username) = LOWER(:username)")
    fun deductEmergencyLeave(username: String, hours: Int)
}
