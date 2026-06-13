package com.asisyah.whooshticketapp.di

import com.asisyah.whooshticketapp.data.datasource.RemoteDataSource
import com.asisyah.whooshticketapp.data.repository.BookingRepository
import com.asisyah.whooshticketapp.domain.usecase.CreateBookingUser
import com.asisyah.whooshticketapp.ui.auth.AuthViewModel
import com.asisyah.whooshticketapp.ui.passenger.PassengerViewModel
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel

/**
 * Manual Dependency Injection Module.
 * Menyediakan instance singleton untuk ViewModel dan UseCase.
 *
 * Catatan: Untuk production, pertimbangkan menggunakan Hilt/Dagger.
 */
object AppModule {

    // Singletons
    private val remoteDataSource by lazy { RemoteDataSource() }
    private val bookingRepository by lazy { BookingRepository(remoteDataSource) }

    // Use Cases
    val createBookingUser: CreateBookingUser by lazy {
        CreateBookingUser(bookingRepository)
    }

    // ViewModels
    val authViewModel: AuthViewModel by lazy { AuthViewModel() }
    val bookingViewModel: BookingViewModel by lazy { BookingViewModel() }
    val passengerViewModel: PassengerViewModel by lazy { PassengerViewModel() }
}