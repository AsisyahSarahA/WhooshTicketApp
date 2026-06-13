package com.asisyah.whooshticketapp.api

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("user") val user: UserInfo,
    @SerializedName("token") val token: String
)

data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class RegisterRequest(
    @SerializedName("full_name") val fullName: String,
    @SerializedName("email") val email: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("password") val password: String
)

data class UserInfo(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("email") val email: String,
    @SerializedName("phone") val phone: String
)

data class StationResponse(
    @SerializedName("station_id") val stationId: Int,
    @SerializedName("station_name") val stationName: String,
    @SerializedName("city") val city: String,
    @SerializedName("code") val code: String
)

data class ScheduleResponse(
    @SerializedName("schedule_id") val scheduleId: Int,
    @SerializedName("departure_time") val departureTime: String,
    @SerializedName("arrival_time") val arrivalTime: String,
    @SerializedName("price") val price: Double,
    @SerializedName("train") val train: TrainInfo,
    @SerializedName("departure_station") val departureStation: StationInfo,
    @SerializedName("arrival_station") val arrivalStation: StationInfo
)

data class TrainInfo(
    @SerializedName("train_name") val trainName: String,
    @SerializedName("train_code") val trainCode: String
)

data class StationInfo(
    @SerializedName("station_name") val stationName: String,
    @SerializedName("code") val code: String
)

data class SeatResponse(
    @SerializedName("seat_id") val seatId: Int,
    @SerializedName("seat_number") val seatNumber: String,
    @SerializedName("class") val seatClass: String,
    @SerializedName("is_available") val isAvailable: Boolean
)

data class CheckoutRequest(
    @SerializedName("schedule_id") val scheduleId: Int,
    @SerializedName("passengers") val passengers: List<PassengerRequest>
)

data class PassengerRequest(
    @SerializedName("full_name") val fullName: String,
    @SerializedName("id_number") val idNumber: String,
    @SerializedName("seat_id") val seatId: Int
)

data class CheckoutResponse(
    @SerializedName("status") val status: String,
    @SerializedName("booking_id") val bookingId: Int,
    @SerializedName("booking_code") val bookingCode: String,
    @SerializedName("snap_token") val snapToken: String
)

data class BookingResponse(
    @SerializedName("booking_id") val bookingId: Int,
    @SerializedName("booking_code") val bookingCode: String,
    @SerializedName("total_price") val totalPrice: Double,
    @SerializedName("status") val status: String,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("schedule") val schedule: ScheduleResponse,
    @SerializedName("passengers") val passengers: List<PassengerDetailResponse>,
    @SerializedName("tickets") val tickets: List<TicketResponse>
)

data class PassengerDetailResponse(
    @SerializedName("full_name") val fullName: String,
    @SerializedName("id_number") val idNumber: String,
    @SerializedName("seat") val seat: SeatResponse
)

data class TicketResponse(
    @SerializedName("ticket_id") val ticketId: Int,
    @SerializedName("qr_code") val qrCode: String,
    @SerializedName("ticket_status") val ticketStatus: String
)
