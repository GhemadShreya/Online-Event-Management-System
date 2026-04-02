package com.eventmanagement.api

import com.eventmanagement.models.*
import retrofit2.http.*

interface ApiService {
    
    // Auth Endpoints
    @POST("/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
    
    @POST("/register")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse
    
    // Events Endpoints
    @GET("/events")
    suspend fun getEvents(): EventResponse
    
    @GET("/event/{id}")
    suspend fun getEventDetail(@Path("id") eventId: Int): EventResponse
    
    @POST("/create_event")
    suspend fun createEvent(@Body request: CreateEventRequest): CreateEventResponse
    
    @PUT("/edit_event/{id}")
    suspend fun editEvent(
        @Path("id") eventId: Int,
        @Body request: CreateEventRequest
    ): CreateEventResponse
    
    @DELETE("/event/{id}")
    suspend fun deleteEvent(@Path("id") eventId: Int): CreateEventResponse
    
    // Registration Endpoints
    @POST("/register_event")
    suspend fun registerForEvent(@Body request: RegisterEventRequest): RegisterEventResponse
    
    @GET("/my_registrations")
    suspend fun getMyRegistrations(): RegistrationResponse
    
    @GET("/event/{id}/attendees")
    suspend fun getEventAttendees(@Path("id") eventId: Int): RegistrationResponse
    
    // User Endpoints
    @GET("/users")
    suspend fun getUsers(): UserListResponse
    
    @PUT("/user/{id}")
    suspend fun updateUser(
        @Path("id") userId: Int,
        @Body user: User
    ): UserResponse
    
    @DELETE("/user/{id}")
    suspend fun deleteUser(@Path("id") userId: Int): UserResponse
    
    // Admin Dashboard
    @GET("/admin/stats")
    suspend fun getDashboardStats(): DashboardResponse
}

data class UserListResponse(
    val success: Boolean,
    val data: List<User> = emptyList()
)

data class UserResponse(
    val success: Boolean,
    val message: String,
    val user: User?
)

data class DashboardResponse(
    val success: Boolean,
    val stats: DashboardStats?
)
