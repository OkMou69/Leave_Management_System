package com.example.leavesystem.admin

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveData

class AdminProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_admin_profile
        )

        val tvAdminName =
            findViewById<TextView>(R.id.tvAdminName)

        val tvRole =
            findViewById<TextView>(R.id.tvRole)

        val tvDepartment =
            findViewById<TextView>(R.id.tvDepartment)

        val tvPendingCount =
            findViewById<TextView>(R.id.tvPendingCount)

        val tvApprovedCount =
            findViewById<TextView>(R.id.tvApprovedCount)

        val tvRejectedCount =
            findViewById<TextView>(R.id.tvRejectedCount)

        tvAdminName.text =
            EmployeeSession.employeeName

        tvRole.text =
            "Role: Administrator"

        tvDepartment.text =
            "Department: ${EmployeeSession.department}"

        val departmentLeaves =
            LeaveData.leaveApplications.filter {

                it.department ==
                        EmployeeSession.department
            }

        tvPendingCount.text =
            departmentLeaves.count {
                it.status == "Pending"
            }.toString()

        tvApprovedCount.text =
            departmentLeaves.count {
                it.status == "Approved"
            }.toString()

        tvRejectedCount.text =
            departmentLeaves.count {
                it.status == "Rejected"
            }.toString()
    }
}