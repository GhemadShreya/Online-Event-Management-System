package com.eventmanagement.models

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int = 0,
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val role: String = "User"
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val user: User?
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val role: String = "User"
)

data class RegisterResponse(
    val success: Boolean,
    val message: String
)
