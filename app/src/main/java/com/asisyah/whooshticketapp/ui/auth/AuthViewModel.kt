package com.asisyah.whooshticketapp.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.asisyah.whooshticketapp.api.RetrofitClient
import com.asisyah.whooshticketapp.api.LoginRequest
import com.asisyah.whooshticketapp.api.RegisterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val error: String? = null,
    val token: String? = null,
    val userId: Int? = null,
    val userName: String? = null,
    val userEmail: String? = null
)

class AuthViewModel : ViewModel() {
    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            try {
                val response = RetrofitClient.instance.login(LoginRequest(email, password))
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    RetrofitClient.setToken(body.token)
                    _authState.value = AuthState(
                        isLoading = false,
                        isLoggedIn = true,
                        token = body.token,
                        userId = body.user.userId,
                        userName = body.user.fullName,
                        userEmail = body.user.email
                    )
                } else {
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        error = response.errorBody()?.string() ?: "Login gagal"
                    )
                }
            } catch (e: Exception) {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun register(fullName: String, email: String, phone: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            try {
                val response = RetrofitClient.instance.register(RegisterRequest(fullName, email, phone, password))
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    RetrofitClient.setToken(body.token)
                    _authState.value = AuthState(
                        isLoading = false,
                        isLoggedIn = true,
                        token = body.token,
                        userId = body.user.userId,
                        userName = body.user.fullName,
                        userEmail = body.user.email
                    )
                } else {
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        error = "Registrasi gagal"
                    )
                }
            } catch (e: Exception) {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun logout() {
        RetrofitClient.setToken("")
        _authState.value = AuthState()
    }

    fun clearError() {
        _authState.value = _authState.value.copy(error = null)
    }
}