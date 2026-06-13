package com.asisyah.whooshticketapp.data.repository

import com.asisyah.whooshticketapp.api.*
import com.asisyah.whooshticketapp.data.datasource.RemoteDataSource
import com.asisyah.whooshticketapp.domain.model.Booking
import com.asisyah.whooshticketapp.domain.model.BookingStatus
import com.asisyah.whooshticketapp.viewmodel.PassengerData

/**
 * Repository untuk mengelola data booking.
 * Menjembatani antara data source (API) dan domain model.
 */
class BookingRepository(
    private val remoteDataSource: RemoteDataSource = RemoteDataSource()
) {
    // ==================== STATIONS ====================
    suspend fun getStations(): Result<List<StationResponse>> {
        return try {
            val response = remoteDataSource.getStations()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Gagal memuat stasiun: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== SCHEDULES ====================
    suspend fun searchSchedules(
        departureId: Int,
        arrivalId: Int,
        date: String
    ): Result<List<ScheduleResponse>> {
        return try {
            val response = remoteDataSource.searchSchedules(departureId, arrivalId, date)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Jadwal tidak ditemukan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== SEATS ====================
    suspend fun getAvailableSeats(scheduleId: Int): Result<List<SeatResponse>> {
        return try {
            val response = remoteDataSource.getAvailableSeats(scheduleId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Gagal memuat kursi"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ==================== BOOKINGS ====================
    suspend fun createBooking(
        scheduleId: Int,
        passengers: List<PassengerData>
    ): Booking {
        val request = CheckoutRequest(
            scheduleId = scheduleId,
            passengers = passengers.map {
                PassengerRequest(
                    fullName = it.fullName,
                    idNumber = it.idNumber,
                    seatId = it.seatId
                )
            }
        )

        val response = remoteDataSource.checkoutBooking(request)
        if (response.isSuccessful && response.body() != null) {
            val body = response.body()!!
            return Booking(
                bookingId = body.bookingId,
                userId = 0, // Akan diisi dari AuthState
                scheduleId = scheduleId,
                bookingCode = body.bookingCode,
                bookingDate = "",
                totalPrice = 0.0,
                status = BookingStatus.PENDING
            )
        } else {
            throw Exception("Checkout gagal: ${response.message()}")
        }
    }

    // ==================== PAYMENT ====================
    fun getPaymentUrl(snapToken: String): String {
        return remoteDataSource.getPaymentUrl(snapToken)
    }
}