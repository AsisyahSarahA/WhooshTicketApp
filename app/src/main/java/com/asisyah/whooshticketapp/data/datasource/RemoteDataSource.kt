package com.asisyah.whooshticketapp.data.datasource

import com.asisyah.whooshticketapp.api.*
import retrofit2.Response

/**
 * Remote Data Source untuk komunikasi dengan API Laravel backend.
 * Semua endpoint API dipanggil dari sini.
 */
class RemoteDataSource {

    private val apiService = RetrofitClient.instance

    // ==================== AUTH ====================
    suspend fun login(email: String, password: String): Response<AuthResponse> {
        return apiService.login(LoginRequest(email, password))
    }

    suspend fun register(
        fullName: String,
        email: String,
        phone: String,
        password: String
    ): Response<AuthResponse> {
        return apiService.register(RegisterRequest(fullName, email, phone, password))
    }

    // ==================== STATIONS ====================
    suspend fun getStations(): Response<List<StationResponse>> {
        return apiService.getStations()
    }

    // ==================== SCHEDULES ====================
    suspend fun searchSchedules(
        departureId: Int,
        arrivalId: Int,
        date: String
    ): Response<List<ScheduleResponse>> {
        return apiService.searchSchedules(departureId, arrivalId, date)
    }

    // ==================== SEATS ====================
    suspend fun getAvailableSeats(scheduleId: Int): Response<List<SeatResponse>> {
        return apiService.getAvailableSeats(scheduleId)
    }

    // ==================== BOOKINGS ====================
    suspend fun checkoutBooking(request: CheckoutRequest): Response<CheckoutResponse> {
        return apiService.checkoutBooking(request)
    }

    // ==================== PAYMENT ====================
    fun getPaymentUrl(snapToken: String): String {
        return "https://app.sandbox.midtrans.com/snap/v2/vtweb/$snapToken"
    }
}