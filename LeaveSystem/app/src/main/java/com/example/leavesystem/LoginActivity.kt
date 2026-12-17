package com.example.leavesystem

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity
import android.widget.RadioButton
import com.example.leavesystem.model.UserData
import com.example.leavesystem.model.EmployeeSession
import com.example.leavesystem.admin.AdminDashboardActivity
import com.example.leavesystem.employee.EmployeeDashboardActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val email =
                findViewById<EditText>(R.id.etEmail)

            val password =
                findViewById<EditText>(R.id.etPassword)

            if (
                email.text.isEmpty() ||
                password.text.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val username =
                email.text.toString()

            val user =
                UserData.users.find {

                    it.username == username &&
                            it.password == password.text.toString()
                }

            if (user == null) {

                Toast.makeText(
                    this,
                    "Invalid username or password",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            EmployeeSession.username =
                user.username

            EmployeeSession.currentUser =
                user

            EmployeeSession.employeeName =
                user.username.replaceFirstChar {
                    it.uppercase()
                }

            EmployeeSession.department =
                user.department

            EmployeeSession.role =
                user.role



            Toast.makeText(
                this,
                "✓ Login Successful",
                Toast.LENGTH_SHORT
            ).show()

            android.os.Handler(
                android.os.Looper.getMainLooper()
            ).postDelayed({

                if (user.role == "ADMIN") {

                    startActivity(
                        Intent(
                            this,
                            AdminDashboardActivity::class.java
                        )
                    )

                } else {

                    startActivity(
                        Intent(
                            this,
                            EmployeeDashboardActivity::class.java
                        )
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