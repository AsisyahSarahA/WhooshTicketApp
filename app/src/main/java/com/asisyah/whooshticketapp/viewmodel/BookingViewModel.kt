package com.asisyah.whooshticketapp.viewmodel

import androidx.lifecycle.ViewModel
import com.asisyah.whooshticketapp.api.ScheduleResponse
import com.asisyah.whooshticketapp.api.SeatResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class PassengerData(
    val fullName: String,
    val idNumber: String,
    val seatId: Int,
    val gender: String = "",
    val birthDate: String = ""
)

class BookingViewModel : ViewModel() {
    private val _selectedSchedule = MutableStateFlow<ScheduleResponse?>(null)
    val selectedSchedule: StateFlow<ScheduleResponse?> = _selectedSchedule

    private val _selectedClass = MutableStateFlow<String>("economy")
    val selectedClass: StateFlow<String> = _selectedClass

    private val _selectedSeats = MutableStateFlow<List<SeatResponse>>(emptyList())
    val selectedSeats: StateFlow<List<SeatResponse>> = _selectedSeats

    private val _passengers = MutableStateFlow<List<PassengerData>>(emptyList())
    val passengers: StateFlow<List<PassengerData>> = _passengers

    private val _bookingCode = MutableStateFlow<String?>(null)
    val bookingCode: StateFlow<String?> = _bookingCode

    fun setSchedule(schedule: ScheduleResponse) {
        _selectedSchedule.value = schedule
    }

    fun setSelectedClass(cls: String) {
        _selectedClass.value = cls
    }

    fun addSeat(seat: SeatResponse) {
        if (_selectedSeats.value.none { it.seatId == seat.seatId }) {
            _selectedSeats.value = _selectedSeats.value + seat
        }
    }

    fun removeSeat(seatId: Int) {
        _selectedSeats.value = _selectedSeats.value.filter { it.seatId != seatId }
    }

    fun addPassenger(passenger: PassengerData) {
        _passengers.value = _passengers.value + passenger
    }

    fun updatePassenger(index: Int, passenger: PassengerData) {
        _passengers.value = _passengers.value.toMutableList().apply {
            if (index in indices) set(index, passenger)
        }
    }

    fun removePassenger(index: Int) {
        _passengers.value = _passengers.value.toMutableList().apply {
            if (index in indices) removeAt(index)
        }
    }

    fun setPassengers(list: List<PassengerData>) {
        _passengers.value = list
    }

    fun setBookingCode(code: String) {
        _bookingCode.value = code
    }

    fun clearBooking() {
        _selectedSchedule.value = null
        _selectedClass.value = "economy"
        _selectedSeats.value = emptyList()
        _passengers.value = emptyList()
        _bookingCode.value = null
    }

    fun getTotalPrice(): Double {
        val price = _selectedSchedule.value?.price ?: 0.0
        return price * _passengers.value.size
    }
}