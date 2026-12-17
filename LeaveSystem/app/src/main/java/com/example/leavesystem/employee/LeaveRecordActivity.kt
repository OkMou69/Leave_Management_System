package com.example.leavesystem.employee

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveData

class LeaveRecordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_leave_records
        )

        val rvLeaveRecords =
            findViewById<RecyclerView>(
                R.id.rvLeaveRecords
            )

        val layoutEmpty =
            findViewById<LinearLayout>(
                R.id.layoutEmpty
            )

        val myRecords =
            LeaveData.leaveApplications.filter {

                it.employeeName.equals(
                    EmployeeSession.employeeName,
                    ignoreCase = true
                )
            }

        if (myRecords.isEmpty()) {

            layoutEmpty.visibility =
                View.VISIBLE

            rvLeaveRecords.visibility =
                View.GONE

        } else {

            layoutEmpty.visibility =
                View.GONE

            rvLeaveRecords.visibility =
                View.VISIBLE

            rvLeaveRecords.layoutManager =
                LinearLayoutManager(this)

            rvLeaveRecords.adapter =
                LeaveRecordAdapter(myRecords)
        }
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