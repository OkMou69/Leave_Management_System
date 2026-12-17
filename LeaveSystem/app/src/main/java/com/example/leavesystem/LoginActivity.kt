package com.example.leavesystem

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.leavesystem.admin.AdminDashboardActivity
import com.example.leavesystem.employee.EmployeeDashboardActivity
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.model.LeaveRepository
import com.example.leavesystem.model.PasswordHasher
import com.example.leavesystem.model.UserRepository

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        UserRepository.init(this)
        LeaveRepository.init(this)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)

        btnLogin.setOnClickListener {
            val username = email.text.toString().trim()
            val inputPassword = password.text.toString()

            if (username.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val user = UserRepository.getUserByUsername(username)
            if (user == null || !PasswordHasher.verifyPassword(inputPassword, user.password)) {
                Toast.makeText(
                    this,
                    "Invalid username or password",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            EmployeeSession.username = user.username
            EmployeeSession.currentUser = user
            EmployeeSession.employeeName = user.username.replaceFirstChar {
                it.uppercase()
            }
            EmployeeSession.department = user.department
            EmployeeSession.role = user.role

            Toast.makeText(
                this,
                "✓ Login Successful",
                Toast.LENGTH_SHORT
            ).show()

            Handler(Looper.getMainLooper()).postDelayed({
                if (user.role == "ADMIN") {
                    startActivity(
                        Intent(this, AdminDashboardActivity::class.java)
                    )
                } else {
                    startActivity(
                        Intent(this, EmployeeDashboardActivity::class.java)
                    )
                    @Suppress("DEPRECATION")
                    overridePendingTransition(
                        R.anim.slide_in_right,
                        R.anim.slide_out_left
                    )
                }
                finish()
            }, 1500)
        }
    }
}
