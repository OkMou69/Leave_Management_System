package com.example.leavesystem.admin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.LoginActivity
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveData

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var tvPendingCount: TextView

    private lateinit var tvApprovedCount: TextView

    private lateinit var tvRejectedCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_admin_dashboard
        )

        tvPendingCount =
            findViewById(R.id.tvPendingCount)

        tvApprovedCount =
            findViewById(R.id.tvApprovedCount)

        tvRejectedCount =
            findViewById(R.id.tvRejectedCount)

        findViewById<TextView>(
            R.id.tvAdminName
        ).text =
            EmployeeSession.employeeName

        findViewById<TextView>(
            R.id.tvDepartment
        ).text =
            "Department: ${EmployeeSession.department}"

        updateStatistics()

        val btnPendingLeaves =
            findViewById<Button>(
                R.id.btnPendingLeaves
            )

        val btnApproveReject =
            findViewById<Button>(
                R.id.btnApproveReject
            )

        val btnAdminProfile =
            findViewById<Button>(
                R.id.btnAdminProfile
            )

        val btnLogout =
            findViewById<Button>(
                R.id.btnLogout
            )

        btnPendingLeaves.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PendingLeaveActivity::class.java
                )
            )
        }

        btnApproveReject.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LeaveHistoryActivity::class.java
                )
            )
        }

        btnAdminProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AdminProfileActivity::class.java
                )
            )
        }

        btnLogout.setOnClickListener {

            EmployeeSession.clearSession()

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

        val departmentLeaves =
            LeaveData.leaveApplications.filter {

                it.department ==
                        EmployeeSession.department
            }

        val pendingCount =
            departmentLeaves.count {

                it.status == "Pending"
            }

        val approvedCount =
            departmentLeaves.count {

                it.status == "Approved"
            }

        val rejectedCount =
            departmentLeaves.count {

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