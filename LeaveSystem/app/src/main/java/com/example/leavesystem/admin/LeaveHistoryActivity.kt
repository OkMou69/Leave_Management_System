package com.example.leavesystem.admin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveRepository

class LeaveHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_approve_leave)

        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)

        LeaveRepository.init(this)
        val historyList = LeaveRepository.getHistoryByDepartment(EmployeeSession.department)

        rvHistory.layoutManager = LinearLayoutManager(this)
        rvHistory.adapter = LeaveHistoryAdapter(historyList)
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
