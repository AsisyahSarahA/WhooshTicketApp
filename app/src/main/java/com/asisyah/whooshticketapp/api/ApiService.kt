package com.asisyah.whooshticketapp.api

import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // Auth
    @POST("register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    // Public
    @GET("stations")
    suspend fun getStations(): Response<List<StationResponse>>

    @GET("schedules/search")
    suspend fun searchSchedules(
        @Query("departure_station_id") departureId: Int,
        @Query("arrival_station_id") arrivalId: Int,
        @Query("date") date: String
    ): Response<List<ScheduleResponse>>

    // Protected
    @GET("schedules/{id}/seats")
    suspend fun getAvailableSeats(@Path("id") scheduleId: Int): Response<List<SeatResponse>>

    @POST("bookings/checkout")
    suspend fun checkoutBooking(@Body request: CheckoutRequest): Response<CheckoutResponse>

    @GET("bookings/my")
    suspend fun getMyBookings(): Response<List<BookingResponse>>
}