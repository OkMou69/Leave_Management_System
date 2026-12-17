package com.example.leavesystem.model

object EmployeeSession {

    var currentUser: User? = null

    var username = ""

    var role = ""

    var employeeName = ""

    var department = ""

    fun clearSession() {

        currentUser = null

        username = ""

        employeeName = ""

        department = ""

        role = ""
    }
}