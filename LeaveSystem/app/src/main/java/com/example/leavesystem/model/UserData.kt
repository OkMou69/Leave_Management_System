package com.example.leavesystem.model

object UserData {

    val users = mutableListOf(

        User(
            "darien",
            PasswordHasher.hashPassword("123"),
            "IT",
            "EMPLOYEE"
        ),

        User(
            "alex",
            PasswordHasher.hashPassword("123"),
            "HR",
            "EMPLOYEE"
        ),

        User(
            "itadmin",
            PasswordHasher.hashPassword("123"),
            "IT",
            "ADMIN"
        ),

        User(
            "hradmin",
            PasswordHasher.hashPassword("123"),
            "HR",
            "ADMIN"
        )
    )
}
