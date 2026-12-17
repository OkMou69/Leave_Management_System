package com.example.leavesystem.employee

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.R
import java.util.Calendar
import java.time.LocalTime
import java.time.Duration
import com.example.leavesystem.model.LeaveData
import com.example.leavesystem.model.LeaveApplication
import com.example.leavesystem.model.EmployeeSession


class ApplyLeaveActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_apply_leave)

        val spLeaveType =
            findViewById<Spinner>(R.id.spLeaveType)

        val etStartDate =
            findViewById<EditText>(R.id.etStartDate)

        val etEndDate =
            findViewById<EditText>(R.id.etEndDate)

        val etStartTime =
            findViewById<EditText>(R.id.etStartTime)

        val etEndTime =
            findViewById<EditText>(R.id.etEndTime)

        val etReason =
            findViewById<EditText>(R.id.etReason)

        val btnSubmit =
            findViewById<Button>(R.id.btnSubmitLeave)


        // Leave Type Spinner
        val leaveTypes = arrayOf(
            "Annual Leave",
            "Medical Leave",
            "Emergency Leave",
            "Unpaid Leave"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            leaveTypes
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spLeaveType.adapter = adapter

        // Start Date
        etStartDate.setOnClickListener {
            showDatePicker(etStartDate)
        }

        // End Date
        etEndDate.setOnClickListener {
            showDatePicker(etEndDate)
        }

        // Start Time
        etStartTime.setOnClickListener {
            showTimePicker(etStartTime)
        }

        // End Time
        etEndTime.setOnClickListener {
            showTimePicker(etEndTime)
        }

        btnSubmit.setOnClickListener {

            if (
                etStartDate.text.isEmpty() ||
                etEndDate.text.isEmpty() ||
                etStartTime.text.isEmpty() ||
                etEndTime.text.isEmpty() ||
                etReason.text.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val startDate =
                etStartDate.text.toString()

            val endDate =
                etEndDate.text.toString()

            val startParts =
                startDate.split("/")

            val endParts =
                endDate.split("/")

            val start =
                java.util.Calendar.getInstance().apply {
                    set(
                        startParts[2].toInt(),
                        startParts[1].toInt() - 1,
                        startParts[0].toInt()
                    )
                }

            val end =
                java.util.Calendar.getInstance().apply {
                    set(
                        endParts[2].toInt(),
                        endParts[1].toInt() - 1,
                        endParts[0].toInt()
                    )
                }

            if (end.before(start)) {

                Toast.makeText(
                    this,
                    "End Date must be later than Start Date",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val startHour =
                etStartTime.text.toString()
                    .split(":")[0]
                    .toInt()

            val endHour =
                etEndTime.text.toString()
                    .split(":")[0]
                    .toInt()

            if (endHour <= startHour) {

                Toast.makeText(
                    this,
                    "End Time must be later than Start Time",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val totalHours =
                endHour - startHour

            if (totalHours > 8) {

                Toast.makeText(
                    this,
                    "Maximum leave duration is 8 hours",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val currentUser =
                EmployeeSession.currentUser

            val availableBalance =
                when (
                    spLeaveType.selectedItem.toString()
                ) {

                    "Annual Leave" ->
                        currentUser?.annualLeaveBalance ?: 0

                    "Medical Leave" ->
                        currentUser?.medicalLeaveBalance ?: 0

                    "Emergency Leave" ->
                        currentUser?.emergencyLeaveBalance ?: 0

                    else -> Int.MAX_VALUE
                }

            if (totalHours > availableBalance) {

                Toast.makeText(
                    this,
                    "Insufficient Leave Balance",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val leaveApplication =
                LeaveApplication(

                    employeeName =
                        EmployeeSession.username,

                    department =
                        EmployeeSession.department,

                    leaveType =
                        spLeaveType.selectedItem.toString(),

                    startDate =
                        etStartDate.text.toString(),

                    endDate =
                        etEndDate.text.toString(),

                    startTime =
                        etStartTime.text.toString(),

                    endTime =
                        etEndTime.text.toString(),

                    reason =
                        etReason.text.toString(),

                    status = "Pending",

                    totalHours = totalHours
                )

            LeaveData.leaveApplications.add(
                leaveApplication
            )

            Toast.makeText(
                this,
                "Leave Application Submitted",
                Toast.LENGTH_LONG
            ).show()

            finish()
        }
    }

    private fun showDatePicker(editText: EditText) {

        val calendar = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, day ->

                editText.setText(
                    "$day/${month + 1}/$year"
                )

            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showTimePicker(editText: EditText) {

        TimePickerDialog(
            this,
            { _, hour, minute ->

                editText.setText(
                    String.format(
                        "%02d:%02d",
                        hour,
                        minute
                    )
                )

            },
            8,
            0,
            false
        ).show()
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