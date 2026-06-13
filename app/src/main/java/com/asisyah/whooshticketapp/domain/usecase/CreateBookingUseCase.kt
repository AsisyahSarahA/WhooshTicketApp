package com.asisyah.whooshticketapp.domain.usecase

import com.asisyah.whooshticketapp.data.repository.BookingRepository
import com.asisyah.whooshticketapp.domain.model.Booking
import com.asisyah.whooshticketapp.viewmodel.PassengerData

/**
 * Use Case untuk membuat booking baru.
 * Mengikuti alur bisnis:
 * 1. Validasi data penumpang
 * 2. Buat booking dengan status pending
 * 3. Generate booking_code
 * 4. Simpan ke database
 */
class CreateBookingUser(
    private val repository: BookingRepository
) {
    suspend operator fun invoke(
        scheduleId: Int,
        passengers: List<PassengerData>
    ): Result<Booking> {
        // Validasi input
        if (passengers.isEmpty()) {
            return Result.failure(IllegalArgumentException("Minimal 1 penumpang"))
        }

        // Validasi setiap penumpang
        passengers.forEach { passenger ->
            if (passenger.fullName.isBlank()) {
                return Result.failure(IllegalArgumentException("Nama penumpang tidak boleh kosong"))
            }
            if (passenger.idNumber.isBlank()) {
                return Result.failure(IllegalArgumentException("Nomor identitas tidak boleh kosong"))
            }
        }

        return try {
            val result = repository.createBooking(scheduleId, passengers)
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}