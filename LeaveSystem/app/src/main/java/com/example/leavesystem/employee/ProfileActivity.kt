package com.example.leavesystem.employee

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        val tvEmployeeName =
            findViewById<TextView>(R.id.tvEmployeeName)

        val tvDepartment =
            findViewById<TextView>(R.id.tvDepartment)

        val tvAnnualLeave =
            findViewById<TextView>(R.id.tvAnnualLeave)

        val tvMedicalLeave =
            findViewById<TextView>(R.id.tvMedicalLeave)

        val tvEmergencyLeave =
            findViewById<TextView>(R.id.tvEmergencyLeave)

        val user = EmployeeSession.currentUser

        tvEmployeeName.text =
            EmployeeSession.employeeName
                .replaceFirstChar {
                    it.uppercase()
                }

        tvDepartment.text =
            "Department: ${user?.department ?: ""}"

        tvAnnualLeave.text =
            "${user?.annualLeaveBalance ?: 0} Hours"

        tvMedicalLeave.text =
            "${user?.medicalLeaveBalance ?: 0} Hours"

        tvEmergencyLeave.text =
            "${user?.emergencyLeaveBalance ?: 0} Hours"
    }

    override fun finish() {
        super.finish()

        @Suppress("DEPRECATION")
        overridePendingTransition(
            R.anim.slide_in_left,
            R.anim.slide_out_right
        )
    }
}