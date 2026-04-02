package com.eventmanagement.models

import com.google.gson.annotations.SerializedName

data class Registration(
    val id: Int = 0,
    @SerializedName("user_id")
    val userId: Int = 0,
    @SerializedName("event_id")
    val eventId: Int = 0,
    @SerializedName("registration_date")
    val registrationDate: String = ""
)

data class RegisterEventRequest(
    @SerializedName("event_id")
    val eventId: Int
)

data class RegisterEventResponse(
    val success: Boolean,
    val message: String,
    val registration: Registration?
)

data class RegistrationResponse(
    val success: Boolean,
    val data: List<Registration> = emptyList()
)

data class DashboardStats(
    @SerializedName("events_count")
    val eventsCount: Int = 0,
    @SerializedName("users_count")
    val usersCount: Int = 0,
    @SerializedName("registrations_count")
    val registrationsCount: Int = 0,
    @SerializedName("total_revenue")
    val totalRevenue: Double = 0.0
)
