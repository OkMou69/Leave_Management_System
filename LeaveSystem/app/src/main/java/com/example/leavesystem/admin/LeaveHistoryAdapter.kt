package com.example.leavesystem.admin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.LeaveApplication

class LeaveHistoryAdapter(
    private val historyList: List<LeaveApplication>
) : RecyclerView.Adapter<LeaveHistoryAdapter.ViewHolder>() {

    class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val tvEmployee =
            view.findViewById<TextView>(R.id.tvEmployee)

        val tvDepartment =
            view.findViewById<TextView>(R.id.tvDepartment)

        val tvLeaveType =
            view.findViewById<TextView>(R.id.tvLeaveType)

        val tvHours =
            view.findViewById<TextView>(R.id.tvHours)

        val tvReason =
            view.findViewById<TextView>(R.id.tvReason)

        val tvStatus =
            view.findViewById<TextView>(R.id.tvStatus)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_leave_history,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val leave =
            historyList[position]

        holder.tvEmployee.text =
            leave.employeeName

        holder.tvDepartment.text =
            "${leave.department} Department"

        holder.tvLeaveType.text =
            leave.leaveType

        holder.tvHours.text =
            "Hours Requested: ${leave.totalHours}"

        val extraInfo = buildString {
            if (leave.reviewedBy.isNotBlank()) append("\nReviewed by: ${leave.reviewedBy}")
            if (leave.decisionRemark.isNotBlank()) append("\nRemark: ${leave.decisionRemark}")
        }
        holder.tvReason.text = "Reason: ${leave.reason}$extraInfo"

        when (leave.status) {

            "Approved" -> {

                holder.tvStatus.text =
                    "✓ Approved"

                holder.tvStatus.setBackgroundResource(
                    R.drawable.bg_status_approved
                )
            }

            "Rejected" -> {

                holder.tvStatus.text =
                    "✕ Rejected"

                holder.tvStatus.setBackgroundResource(
                    R.drawable.bg_status_rejected
                )
            }

            else -> {

                holder.tvStatus.text =
                    "⏳ Pending"

                holder.tvStatus.setBackgroundResource(
                    R.drawable.bg_status_pending
                )
            }
        }

        if (leave.status == "Approved") {

            holder.tvStatus.setBackgroundColor(
                Color.parseColor("#E8F5E9")
            )

            holder.tvStatus.setTextColor(
                Color.parseColor("#2E7D32")
            )

        } else {

            holder.tvStatus.setBackgroundColor(
                Color.parseColor("#FFEBEE")
            )

            holder.tvStatus.setTextColor(
                Color.parseColor("#C62828")
            )
        }
    }

    override fun getItemCount(): Int {

        return historyList.size
    }
}
