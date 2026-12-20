package com.example.leavesystem.employee

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.LoginActivity
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveRepository

class EmployeeDashboardActivity : AppCompatActivity() {

    private lateinit var tvPendingCount: TextView
    private lateinit var tvApprovedCount: TextView
    private lateinit var tvRejectedCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_employee_dashboard)

        tvPendingCount = findViewById(R.id.tvPendingCount)
        tvApprovedCount = findViewById(R.id.tvApprovedCount)
        tvRejectedCount = findViewById(R.id.tvRejectedCount)

        findViewById<TextView>(R.id.tvUserName).text = EmployeeSession.employeeName

        findViewById<Button>(R.id.btnApplyLeave).setOnClickListener {
            startActivity(Intent(this, ApplyLeaveActivity::class.java))
        }

        findViewById<Button>(R.id.btnRecords).setOnClickListener {
            startActivity(Intent(this, LeaveRecordActivity::class.java))
        }

        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            EmployeeSession.clearSession()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        updateStatistics()
    }

    private fun updateStatistics() {
        LeaveRepository.init(this)
        val myLeaves = LeaveRepository.getLeavesByEmployee(EmployeeSession.username)

        tvPendingCount.text = myLeaves.count { it.status == "Pending" }.toString()
        tvApprovedCount.text = myLeaves.count { it.status == "Approved" }.toString()
        tvRejectedCount.text = myLeaves.count { it.status == "Rejected" }.toString()
    }

    override fun finish() {
        super.finish()
        @Suppress("DEPRECATION")
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}
