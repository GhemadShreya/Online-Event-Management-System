package com.eventmanagement.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Event(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    @SerializedName("event_date")
    val eventDate: String = "",
    val venue: String = "",
    val fees: Double = 0.0,
    @SerializedName("total_seats")
    val totalSeats: Int = 0,
    @SerializedName("available_seats")
    val availableSeats: Int = 0
) : Serializable

data class CreateEventRequest(
    val title: String,
    val description: String,
    @SerializedName("event_date")
    val eventDate: String,
    val venue: String,
    val fees: Double,
    @SerializedName("total_seats")
    val totalSeats: Int
)

data class CreateEventResponse(
    val success: Boolean,
    val message: String,
    val event: Event?
)

data class EventResponse(
    val success: Boolean,
    val data: List<Event> = emptyList(),
    val event: Event? = null
)
