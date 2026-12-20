package com.example.leavesystem.employee

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.LeaveApplication

class LeaveRecordAdapter(
    private val recordList: List<LeaveApplication>
) : RecyclerView.Adapter<LeaveRecordAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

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
                    R.layout.item_leave_record,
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
            recordList[position]

        holder.tvLeaveType.text =
            leave.leaveType

        holder.tvHours.text =
            "Hours Requested: ${leave.totalHours}"

        holder.tvReason.text =
            "Reason: ${leave.reason}"

        when (leave.status) {

            "Approved" -> {

                holder.tvStatus.text =
                    "✓ Approved"

                holder.tvStatus.setBackgroundColor(
                    android.graphics.Color.parseColor("#E8F5E9")
                )

                holder.tvStatus.setTextColor(
                    android.graphics.Color.parseColor("#2E7D32")
                )
            }

            "Rejected" -> {

                holder.tvStatus.text =
                    "✕ Rejected"

                holder.tvStatus.setBackgroundColor(
                    android.graphics.Color.parseColor("#FFEBEE")
                )

                holder.tvStatus.setTextColor(
                    android.graphics.Color.parseColor("#C62828")
                )
            }

            else -> {

                holder.tvStatus.text =
                    "⏳ Pending"

                holder.tvStatus.setBackgroundColor(
                    android.graphics.Color.parseColor("#FFF3E0")
                )

                holder.tvStatus.setTextColor(
                    android.graphics.Color.parseColor("#E65100")
                )
            }
        }
    }

    override fun getItemCount(): Int {

        return recordList.size
    }
}
