package com.example.leavesystem.admin

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveApplication
import com.example.leavesystem.model.LeaveRepository
import com.example.leavesystem.model.UserRepository

class PendingLeaveAdapter(
    private val leaveList: MutableList<LeaveApplication>,
    private val onListEmpty: () -> Unit
) : RecyclerView.Adapter<PendingLeaveAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmployee = view.findViewById<TextView>(R.id.tvEmployee)
        val tvDepartment = view.findViewById<TextView>(R.id.tvDepartment)
        val tvLeaveType = view.findViewById<TextView>(R.id.tvLeaveType)
        val tvReason = view.findViewById<TextView>(R.id.tvReason)
        val tvHours = view.findViewById<TextView>(R.id.tvHours)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)
        val btnApprove = view.findViewById<Button>(R.id.btnApprove)
        val btnReject = view.findViewById<Button>(R.id.btnReject)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pending_leave, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val leave = leaveList[position]

        holder.tvEmployee.text = leave.employeeName
        holder.tvDepartment.text = "${leave.department} Department"
        holder.tvLeaveType.text = leave.leaveType
        holder.tvHours.text = "Hours Requested: ${leave.totalHours}"
        holder.tvReason.text = "Reason: ${leave.reason}"

        when (leave.status) {
            "Approved" -> {
                holder.tvStatus.text = "✓ Approved"
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_approved)
            }
            "Rejected" -> {
                holder.tvStatus.text = "✕ Rejected"
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_rejected)
            }
            else -> {
                holder.tvStatus.text = "⏳ Pending"
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending)
            }
        }

        holder.btnApprove.setOnClickListener {
            showDecisionDialog(holder, leave, "Approved")
        }

        holder.btnReject.setOnClickListener {
            showDecisionDialog(holder, leave, "Rejected")
        }
    }

    private fun showDecisionDialog(
        holder: ViewHolder,
        leave: LeaveApplication,
        newStatus: String
    ) {
        val context = holder.itemView.context
        val etRemark = EditText(context).apply {
            hint = "Enter decision remark (optional)"
        }

        AlertDialog.Builder(context)
            .setTitle("$newStatus Leave")
            .setMessage("Add a remark for ${leave.employeeName}:")
            .setView(etRemark)
            .setPositiveButton("Confirm") { _, _ ->
                val remark = etRemark.text.toString().trim()
                val reviewer = EmployeeSession.username

                LeaveRepository.updateLeaveStatus(
                    leave = leave,
                    newStatus = newStatus,
                    remark = remark,
                    reviewedBy = reviewer
                )

                if (newStatus == "Approved") {
                    UserRepository.deductLeaveBalance(
                        username = leave.employeeName,
                        leaveType = leave.leaveType,
                        hours = leave.totalHours
                    )
                }
                removeItem(holder)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun removeItem(holder: ViewHolder) {
        val currentPosition = holder.adapterPosition
        if (currentPosition != RecyclerView.NO_POSITION) {
            leaveList.removeAt(currentPosition)
            notifyItemRemoved(currentPosition)
            if (leaveList.isEmpty()) {
                onListEmpty()
            }
        }
    }

    override fun getItemCount(): Int = leaveList.size
}
