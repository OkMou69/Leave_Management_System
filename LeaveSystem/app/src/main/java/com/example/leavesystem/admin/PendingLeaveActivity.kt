package com.example.leavesystem.admin

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveData

class PendingLeaveActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_pending_leave
        )

        val rvPendingLeaves =
            findViewById<RecyclerView>(
                R.id.rvPendingLeaves
            )

        val layoutEmpty =
            findViewById<LinearLayout>(
                R.id.layoutEmpty
            )

        val pendingLeaves =
            LeaveData.leaveApplications
                .filter {

                    it.status == "Pending" &&

                            it.department ==
                            EmployeeSession.department

                }
                .toMutableList()

        if (pendingLeaves.isEmpty()) {

            layoutEmpty.visibility =
                View.VISIBLE

            rvPendingLeaves.visibility =
                View.GONE

        } else {

            layoutEmpty.visibility =
                View.GONE

            rvPendingLeaves.visibility =
                View.VISIBLE

            rvPendingLeaves.layoutManager =
                LinearLayoutManager(this)

            rvPendingLeaves.adapter =
                PendingLeaveAdapter(
                    pendingLeaves
                ) {

                    android.widget.Toast.makeText(
                        this,
                        "All leave requests processed",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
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