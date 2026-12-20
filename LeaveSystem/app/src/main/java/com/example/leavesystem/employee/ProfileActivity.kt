package com.example.leavesystem.employee

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.UserRepository

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        UserRepository.init(this)
    }

    override fun onResume() {
        super.onResume()
        bindProfileData()
    }

    private fun bindProfileData() {
        val user = UserRepository.getUserByUsername(EmployeeSession.username)
            ?: EmployeeSession.currentUser

        findViewById<TextView>(R.id.tvEmployeeName).text =
            EmployeeSession.employeeName.replaceFirstChar { it.uppercase() }
        findViewById<TextView>(R.id.tvDepartment).text = "Department: ${user?.department.orEmpty()}"
        findViewById<TextView>(R.id.tvAnnualLeave).text = "${user?.annualLeaveBalance ?: 0} Hours"
        findViewById<TextView>(R.id.tvMedicalLeave).text = "${user?.medicalLeaveBalance ?: 0} Hours"
        findViewById<TextView>(R.id.tvEmergencyLeave).text = "${user?.emergencyLeaveBalance ?: 0} Hours"
    }

    override fun finish() {
        super.finish()
        @Suppress("DEPRECATION")
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}
