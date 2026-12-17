package com.example.leavesystem.admin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.leavesystem.R
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveApplication
import com.example.leavesystem.model.UserData

class PendingLeaveAdapter(
    private val leaveList: MutableList<LeaveApplication>,
    private val onListEmpty: () -> Unit
) : RecyclerView.Adapter<PendingLeaveAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val tvEmployee: TextView = view.findViewById(R.id.tvEmployee)
        val tvDepartment: TextView = view.findViewById(R.id.tvDepartment)
        val tvLeaveType: TextView = view.findViewById(R.id.tvLeaveType)
        val tvReason: TextView = view.findViewById(R.id.tvReason)
        val tvHours: TextView = view.findViewById(R.id.tvHours)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnApprove: Button = view.findViewById(R.id.btnApprove)
        val btnReject: Button = view.findViewById(R.id.btnReject)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pending_leave, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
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
            showDecisionDialog(
                holder = holder,
                leave = leave,
                newStatus = "Approved",
                title = "Approve Leave Request",
                hint = "Enter decision remark (optional)",
                onConfirm = {
                    val employee = UserData.users.find {
                        it.username.equals(leave.employeeName, ignoreCase = true)
                    }
                    when (leave.leaveType) {
                        "Annual Leave" -> employee?.annualLeaveBalance =
                            (employee?.annualLeaveBalance ?: 0) - leave.totalHours
                        "Medical Leave" -> employee?.medicalLeaveBalance =
                            (employee?.medicalLeaveBalance ?: 0) - leave.totalHours
                        "Emergency Leave" -> employee?.emergencyLeaveBalance =
                            (employee?.emergencyLeaveBalance ?: 0) - leave.totalHours
                    }
                }
            )
        }

        holder.btnReject.setOnClickListener {
            showDecisionDialog(
                holder = holder,
                leave = leave,
                newStatus = "Rejected",
                title = "Reject Leave Request",
                hint = "Enter rejection remark (optional)"
            )
        }
    }

    private fun showDecisionDialog(
        holder: ViewHolder,
        leave: LeaveApplication,
        newStatus: String,
        title: String,
        hint: String,
        onConfirm: (() -> Unit)? = null
    ) {
        val inputRemark = EditText(holder.itemView.context).apply {
            this.hint = hint
        }

        AlertDialog.Builder(holder.itemView.context)
            .setTitle(title)
            .setView(inputRemark)
            .setPositiveButton("Confirm") { _, _ ->
                leave.status = newStatus
                leave.decisionRemark = inputRemark.text.toString().trim()
                    .ifEmpty { "No remark provided" }
                leave.reviewedBy = EmployeeSession.username
                onConfirm?.invoke()

                val currentPosition = holder.adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {
                    leaveList.removeAt(currentPosition)
                    notifyItemRemoved(currentPosition)
                    if (leaveList.isEmpty()) {
                        onListEmpty()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun getItemCount(): Int {
        return leaveList.size
    }
}
