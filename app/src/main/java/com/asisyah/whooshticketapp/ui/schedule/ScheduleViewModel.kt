package com.asisyah.whooshticketapp.ui.schedule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.asisyah.whooshticketapp.api.RetrofitClient
import com.asisyah.whooshticketapp.api.ScheduleResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ScheduleState(
    val isLoading: Boolean = false,
    val schedules: List<ScheduleResponse> = emptyList(),
    val error: String? = null
)

class ScheduleViewModel : ViewModel() {
    private val _state = MutableStateFlow(ScheduleState())
    val state: StateFlow<ScheduleState> = _state

    fun searchSchedules(fromId: Int, toId: Int, date: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val response = RetrofitClient.instance.searchSchedules(fromId, toId, date)
                if (response.isSuccessful) {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        schedules = response.body() ?: emptyList()
                    )
                } else {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Gagal memuat jadwal"
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}
