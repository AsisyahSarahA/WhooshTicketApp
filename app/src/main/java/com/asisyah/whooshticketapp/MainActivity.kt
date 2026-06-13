package com.asisyah.whooshticketapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.asisyah.whooshticketapp.ui.theme.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.auth.LoginScreen
import com.asisyah.whooshticketapp.ui.auth.RegisterScreen
import com.asisyah.whooshticketapp.ui.booking.PassengerInputScreen
import com.asisyah.whooshticketapp.ui.booking.SummaryScreen
import com.asisyah.whooshticketapp.ui.home.HomeScreen
import com.asisyah.whooshticketapp.ui.passenger.PassengerDetailScreen
import com.asisyah.whooshticketapp.ui.passenger.PassengerListScreen
import com.asisyah.whooshticketapp.ui.payment.PaymentScreen
import com.asisyah.whooshticketapp.ui.classselection.ClassSelectionScreen
import com.asisyah.whooshticketapp.ui.schedule.ScheduleListScreen
import com.asisyah.whooshticketapp.ui.seat.SeatSelectionScreen
import com.asisyah.whooshticketapp.ui.splash.SplashScreen
import com.asisyah.whooshticketapp.ui.theme.BackgroundLight
import com.asisyah.whooshticketapp.ui.theme.WhooshCrimson
import com.asisyah.whooshticketapp.ui.theme.WhooshTicketAppTheme
import com.asisyah.whooshticketapp.ui.tickets.MyTicketsScreen
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WhooshTicketAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundLight
                ) {
                    val navController = rememberNavController()
                    val bookingViewModel: BookingViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Splash.route
                    ) {
                        // ==================== AUTH FLOW ====================
                        composable(Screen.Splash.route) {
                            SplashScreen(navController)
                        }
                        composable(Screen.Login.route) {
                            LoginScreen(navController)
                        }
                        composable(Screen.Register.route) {
                            RegisterScreen(navController)
                        }

                        // ==================== MAIN NAVIGATION ====================
                        composable(Screen.Home.route) {
                            HomeScreen(navController)
                        }
                        composable(Screen.MyTickets.route) {
                            MyTicketsScreen(navController)
                        }
                        composable(Screen.Me.route) {
                            MeScreen(navController)
                        }

                        // ==================== BOOKING FLOW ====================
                        composable(
                            route = "${Screen.ScheduleList.route}/{fromId}/{toId}/{date}",
                            arguments = listOf(
                                navArgument("fromId") { type = NavType.IntType },
                                navArgument("toId") { type = NavType.IntType },
                                navArgument("date") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            ScheduleListScreen(
                                navController = navController,
                                viewModel = bookingViewModel,
                                fromId = backStackEntry.arguments?.getInt("fromId") ?: 0,
                                toId = backStackEntry.arguments?.getInt("toId") ?: 0,
                                date = backStackEntry.arguments?.getString("date") ?: ""
                            )
                        }

                        composable(
                            route = "${Screen.ClassSelection.route}/{scheduleId}",
                            arguments = listOf(
                                navArgument("scheduleId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            ClassSelectionScreen(
                                navController = navController,
                                viewModel = bookingViewModel,
                                scheduleId = backStackEntry.arguments?.getInt("scheduleId") ?: 0
                            )
                        }

                        composable(
                            route = "${Screen.SeatSelection.route}/{scheduleId}",
                            arguments = listOf(
                                navArgument("scheduleId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            SeatSelectionScreen(
                                navController = navController,
                                viewModel = bookingViewModel,
                                scheduleId = backStackEntry.arguments?.getInt("scheduleId") ?: 0
                            )
                        }

                        composable(Screen.PassengerList.route) {
                            PassengerListScreen(navController, bookingViewModel)
                        }

                        composable(Screen.PassengerDetail.route) {
                            PassengerDetailScreen(navController, bookingViewModel)
                        }

                        composable(Screen.PassengerInput.route) {
                            PassengerInputScreen(navController, bookingViewModel)
                        }

                        // ✅ SummaryScreen - pastikan hanya 1 import dari ui.booking
                        composable(Screen.Summary.route) {
                            SummaryScreen(
                                navController = navController,
                                viewModel = bookingViewModel
                            )
                        }

                        composable(
                            route = "${Screen.Payment.route}/{snapToken}",
                            arguments = listOf(
                                navArgument("snapToken") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            PaymentScreen(
                                navController = navController,
                                snapToken = backStackEntry.arguments?.getString("snapToken") ?: ""
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==================== ME SCREEN (Redesigned) ====================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeScreen(navController: androidx.navigation.NavController) {
    Scaffold(
        containerColor = Color(0xFFF8F9FA),
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home", fontSize = 11.sp) },
                    selected = false,
                    onClick = { navController.navigate(Screen.Home.route) },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ConfirmationNumber, contentDescription = null) },
                    label = { Text("My Tickets", fontSize = 11.sp) },
                    selected = false,
                    onClick = { navController.navigate(Screen.MyTickets.route) },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Me", fontSize = 11.sp) },
                    selected = true,
                    onClick = { },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = WhooshCrimson, selectedTextColor = WhooshCrimson, indicatorColor = WhooshCrimson.copy(alpha = 0.1f))
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            // Profile Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().background(Color.White).padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(60.dp).clip(androidx.compose.foundation.shape.CircleShape).background(WhooshCrimson.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(36.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Asisyah Sarah A", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                }
            }

            // Common Functions
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Common Functions", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                                MeFunctionItem(Icons.Default.AssignmentInd, "Passenger")
                                MeFunctionItem(Icons.Default.Language, "Language")
                                MeFunctionItem(Icons.Default.Lock, "Password")
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                                MeFunctionItem(Icons.Default.Email, "E-mail")
                                MeFunctionItem(Icons.Default.Chat, "Message")
                                MeFunctionItem(Icons.Default.Phone, "WhatsApp")
                            }
                        }
                    }
                }
            }

            // Logout
            item {
                Spacer(modifier = Modifier.height(24.dp))
                TextButton(
                    onClick = { 
                        navController.navigate(Screen.Login.route) { popUpTo(0) }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Log Out", color = WhooshCrimson, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun MeFunctionItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(80.dp)) {
        Icon(icon, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 11.sp, color = DarkSlate, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}
