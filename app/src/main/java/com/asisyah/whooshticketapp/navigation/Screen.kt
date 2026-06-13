package com.asisyah.whooshticketapp.navigation

// Memetakan rute navigasi antar layar tanpa menggunakan XML
sealed class Screen(val route: String) {
    object Splash : Screen("splash_screen")
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")

    // Main Navigation
    object Home : Screen("home_screen")
    object MyTickets : Screen("my_tickets_screen")
    object Me : Screen("me_screen")

    // Booking Flow
    object ScheduleList : Screen("schedule_list_screen")
    object ClassSelection : Screen("class_selection_screen")
    object SeatSelection : Screen("seat_selection_screen")
    object PassengerList : Screen("passenger_list_screen")
    object PassengerDetail : Screen("passenger_detail_screen")
    object PassengerInput : Screen("passenger_input_screen")
    object Summary : Screen("summary_screen")
    object Payment : Screen("payment_screen")
    object PaymentSuccess : Screen("payment_success_screen")
}