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

        val tvEmployee =
            view.findViewById<TextView>(R.id.tvEmployee)

        val tvDepartment =
            view.findViewById<TextView>(R.id.tvDepartment)

        val tvLeaveType =
            view.findViewById<TextView>(R.id.tvLeaveType)

        val tvReason =
            view.findViewById<TextView>(R.id.tvReason)

        val tvHours =
            view.findViewById<TextView>(R.id.tvHours)

        val tvStatus =
            view.findViewById<TextView>(R.id.tvStatus)

        val btnApprove =
            view.findViewById<Button>(R.id.btnApprove)

        val btnReject =
            view.findViewById<Button>(R.id.btnReject)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(
            parent.context
        ).inflate(
            R.layout.item_pending_leave,
            parent,
            false
        )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val leave = leaveList[position]

        holder.tvEmployee.text =
            leave.employeeName

        holder.tvDepartment.text =
            "${leave.department} Department"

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

        holder.btnApprove.setOnClickListener {

            val inputRemark = EditText(holder.itemView.context).apply {
                hint = "Enter decision remark (optional)"
            }

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Approve Leave Request")
                .setView(inputRemark)
                .setPositiveButton("Confirm") { _, _ ->
                    leave.status = "Approved"
                    leave.decisionRemark = inputRemark.text.toString().trim()
                    leave.reviewedBy = EmployeeSession.username

                    val employee =
                        UserData.users.find {
                            it.username.equals(
                                leave.employeeName,
                                ignoreCase = true
                            )
                        }

                    when (leave.leaveType) {

                        "Annual Leave" -> {

                            employee?.annualLeaveBalance =
                                employee?.annualLeaveBalance?.minus(
                                    leave.totalHours
                                ) ?: 0
                        }

                        "Medical Leave" -> {

                            employee?.medicalLeaveBalance =
                                employee?.medicalLeaveBalance?.minus(
                                    leave.totalHours
                                ) ?: 0
                        }

                        "Emergency Leave" -> {

                            employee?.emergencyLeaveBalance =
                                employee?.emergencyLeaveBalance?.minus(
                                    leave.totalHours
                                ) ?: 0
                        }
                    }

                    val currentPosition =
                        holder.adapterPosition

                    if (
                        currentPosition !=
                        RecyclerView.NO_POSITION
                    ) {

                        leaveList.removeAt(
                            currentPosition
                        )

                        notifyItemRemoved(
                            currentPosition
                        )

                        if (leaveList.isEmpty()) {

                            onListEmpty()
                        }
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        holder.btnReject.setOnClickListener {

            val inputRemark = EditText(holder.itemView.context).apply {
                hint = "Enter rejection remark (optional)"
            }

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Reject Leave Request")
                .setView(inputRemark)
                .setPositiveButton("Confirm") { _, _ ->
                    leave.status = "Rejected"
                    leave.decisionRemark = inputRemark.text.toString().trim()
                    leave.reviewedBy = EmployeeSession.username

                    val currentPosition =
                        holder.adapterPosition

                    if (
                        currentPosition !=
                        RecyclerView.NO_POSITION
                    ) {

                        leaveList.removeAt(
                            currentPosition
                        )

                        notifyItemRemoved(
                            currentPosition
                        )

                        if (leaveList.isEmpty()) {

                            onListEmpty()
                        }
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun getItemCount(): Int {
        return leaveList.size
    }
}
