package com.asisyah.whooshticketapp.ui.booking

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.api.CheckoutRequest
import com.asisyah.whooshticketapp.api.PassengerRequest
import com.asisyah.whooshticketapp.api.RetrofitClient
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(navController: NavController, viewModel: BookingViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val schedule by viewModel.selectedSchedule.collectAsState()
    val passengers by viewModel.passengers.collectAsState()
    var isLoading by remember { mutableStateOf(false) }

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    val totalAmount = (schedule?.price ?: 0.0) * passengers.size

    Scaffold(
        containerColor = Color(0xFFF1F4F9),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Unpaid", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = WhooshCrimson)
            )
        },
        bottomBar = {
            Surface(color = Color.White, shadowElevation = 8.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                        Column {
                            Text("Fare", fontSize = 13.sp, color = SoftGray)
                            Text("Total Price", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(currencyFormat.format(totalAmount), fontSize = 13.sp, color = DarkSlate)
                            Text(currencyFormat.format(totalAmount), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = WhooshCrimson)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp)) {
                            Text("Cancel", color = SoftGray)
                        }
                        OutlinedButton(onClick = { }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp)) {
                            Text("Return Trip", color = DarkSlate)
                        }
                        Button(
                            onClick = {
                                scope.launch {
                                    isLoading = true
                                    try {
                                        val request = CheckoutRequest(
                                            scheduleId = schedule!!.scheduleId,
                                            passengers = passengers.map { PassengerRequest(it.fullName, it.idNumber, it.seatId) }
                                        )
                                        val response = RetrofitClient.instance.checkoutBooking(request)
                                        if (response.isSuccessful && response.body() != null) {
                                            navController.navigate("${Screen.Payment.route}/${response.body()!!.snapToken}")
                                        }
                                    } catch (e: Exception) {
                                        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson)
                        ) {
                            if (isLoading) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                            else Text("Pay", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            // 1. Timer
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFF1F2)).padding(12.dp), contentAlignment = Alignment.Center) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("To be paid, remaining time: ", fontSize = 13.sp, color = DarkSlate)
                    Text("19 m 55 s", fontSize = 13.sp, color = WhooshCrimson, fontWeight = FontWeight.Bold)
                }
            }

            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // 2. Trip Info
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Sat, 18 Apr 2026", fontSize = 12.sp, color = SoftGray)
                            Text("54 m", fontSize = 12.sp, color = SoftGray)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("21:25", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                                Text("Halim", fontSize = 13.sp, color = SoftGray)
                            }
                            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("G1063", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
                                Box(modifier = Modifier.width(60.dp).height(1.dp).background(SoftGray))
                            }
                            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                                Text("22:19", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                                Text("Tegalluar Summarecon", fontSize = 13.sp, color = SoftGray, textAlign = androidx.compose.ui.text.style.TextAlign.End)
                            }
                        }
                    }
                }

                // 3. Passenger Info
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Passenger", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        passengers.forEach { p ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(p.fullName, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Surface(color = Color(0xFFF3F4F6), shape = RoundedCornerShape(4.dp)) {
                                            Text("Adult ticket", fontSize = 9.sp, color = SoftGray, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                                        }
                                    }
                                    Text("Identity No. 3206****03", fontSize = 12.sp, color = SoftGray)
                                    Text("Coach 03 | Premium Economy Class 04A", fontSize = 12.sp, color = SoftGray)
                                }
                                Text(currencyFormat.format(schedule?.price ?: 0.0), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                            }
                        }
                    }
                }

                // 4. Reminder
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF3F4F6))) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Reminder", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "1. Please complete the online payment within the specified time.\n2. In case of late payment, the system will cancel the transaction.\n3. You will not be able to purchase additional tickets until you complete payment or cancel this order.",
                            fontSize = 12.sp,
                            color = SoftGray,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}
