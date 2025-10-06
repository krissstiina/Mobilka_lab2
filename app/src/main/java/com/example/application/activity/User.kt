package com.example.application.activity

import java.io.Serializable

data class User(
    val firstName: String,
    val lastName: String,
    val age: Int,
    val email: String,
    val password: String
) : Serializable
