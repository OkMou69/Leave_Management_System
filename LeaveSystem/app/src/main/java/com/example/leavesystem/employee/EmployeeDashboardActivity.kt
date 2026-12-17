package com.example.leavesystem.employee

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.employee.ProfileActivity
import com.example.leavesystem.R
import android.widget.TextView
import com.example.leavesystem.model.LeaveData
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.LoginActivity

class EmployeeDashboardActivity : AppCompatActivity() {

    private lateinit var tvPendingCount: TextView

    private lateinit var tvApprovedCount: TextView

    private lateinit var tvRejectedCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_employee_dashboard
        )

        tvPendingCount =
            findViewById(R.id.tvPendingCount)

        tvApprovedCount =
            findViewById(R.id.tvApprovedCount)

        tvRejectedCount =
            findViewById(R.id.tvRejectedCount)

        val tvUserName =
            findViewById<TextView>(R.id.tvUserName)

        tvUserName.text =
            EmployeeSession.employeeName

        val btnApplyLeave =
            findViewById<Button>(R.id.btnApplyLeave)

        btnApplyLeave.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ApplyLeaveActivity::class.java
                )
            )
        }

        val btnRecords =
            findViewById<Button>(R.id.btnRecords)

        btnRecords.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LeaveRecordActivity::class.java
                )
            )
        }

        val btnProfile =
            findViewById<Button>(R.id.btnProfile)

        btnProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }

        val btnLogout =
            findViewById<Button>(R.id.btnLogout)

        btnLogout.setOnClickListener {

            EmployeeSession.currentUser = null

            EmployeeSession.username = ""

            EmployeeSession.employeeName = ""

            EmployeeSession.department = ""

            EmployeeSession.role = ""

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }


    }
    override fun onResume() {
        super.onResume()

        updateStatistics()
    }

    private fun updateStatistics() {

        val myLeaves =
            LeaveData.leaveApplications.filter {

                it.employeeName.equals(
                    EmployeeSession.employeeName,
                    ignoreCase = true
                )
            }

        val pendingCount =
            myLeaves.count {
                it.status == "Pending"
            }

        val approvedCount =
            myLeaves.count {
                it.status == "Approved"
            }

        val rejectedCount =
            myLeaves.count {
                it.status == "Rejected"
            }

        tvPendingCount.text =
            pendingCount.toString()

        tvApprovedCount.text =
            approvedCount.toString()

        tvRejectedCount.text =
            rejectedCount.toString()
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