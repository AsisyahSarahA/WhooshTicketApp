package com.asisyah.whooshticketapp.ui.passenger

import androidx.lifecycle.ViewModel
import com.asisyah.whooshticketapp.viewmodel.PassengerData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PassengerViewModel : ViewModel() {
    private val _passengers = MutableStateFlow<List<PassengerData>>(emptyList())
    val passengers: StateFlow<List<PassengerData>> = _passengers

    private val _currentPassenger = MutableStateFlow<PassengerData?>(null)
    val currentPassenger: StateFlow<PassengerData?> = _currentPassenger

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

    fun setCurrentPassenger(passenger: PassengerData?) {
        _currentPassenger.value = passenger
    }

    fun clearPassengers() {
        _passengers.value = emptyList()
        _currentPassenger.value = null
    }

    fun getPassengerCount(): Int = _passengers.value.size
}