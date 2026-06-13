package com.asisyah.whooshticketapp.domain.model

data class Booking(
    val bookingId: Int,
    val userId: Int,
    val scheduleId: Int,
    val bookingCode: String,
    val bookingDate: String,
    val totalPrice: Double,
    val status: BookingStatus,
    val passengers: List<Passenger> = emptyList(),
    val payment: Payment? = null,
    val ticket: Ticket? = null
)

enum class BookingStatus {
    PENDING,    // Belum bayar
    PAID,       // Sudah bayar
    CANCELLED,  // Dibatalkan
    COMPLETED   // Sudah digunakan
}

data class Passenger(
    val passengerId: Int,
    val bookingId: Int,
    val fullName: String,
    val idNumber: String,
    val seatId: Int,
    val seatNumber: String = "",
    val seatClass: String = "economy"
)

data class Payment(
    val paymentId: Int,
    val bookingId: Int,
    val paymentMethod: String,
    val amount: Double,
    val paymentStatus: PaymentStatus,
    val paymentDate: String
)

enum class PaymentStatus {
    PENDING,
    SUCCESS,
    FAILED,
    EXPIRED
}

data class Ticket(
    val ticketId: Int,
    val bookingId: Int,
    val qrCode: String,
    val issuedAt: String,
    val isValid: Boolean = true
)

data class Schedule(
    val scheduleId: Int,
    val trainId: Int,
    val trainName: String,
    val trainCode: String,
    val departureStation: String,
    val arrivalStation: String,
    val departureTime: String,
    val arrivalTime: String,
    val price: Double,
    val availableSeats: Int = 0
)