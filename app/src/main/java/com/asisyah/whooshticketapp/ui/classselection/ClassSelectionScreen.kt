package com.asisyah.whooshticketapp.ui.classselection

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.api.ScheduleResponse
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel
import com.asisyah.whooshticketapp.ui.components.ClassItem
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassSelectionScreen(
    navController: NavController,
    viewModel: BookingViewModel,
    scheduleId: Int
) {
    val selectedSchedule by viewModel.selectedSchedule.collectAsState()
    val currentSelectedClass by viewModel.selectedClass.collectAsState()

    Scaffold(
        containerColor = Color(0xFFF1F4F9),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Book", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = WhooshCrimson)
            )
        },
        bottomBar = {
            Column {
                Button(
                    onClick = { navController.navigate("${Screen.SeatSelection.route}/$scheduleId") },
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2E)),
                    modifier = Modifier.fillMaxWidth().height(54.dp)
                ) {
                    Text("Select seat", color = WhooshCrimson, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = { 
                        // Proceed to summary if seats selected
                        navController.navigate(Screen.PassengerInput.route)
                    },
                    shape = RoundedCornerShape(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                    modifier = Modifier.fillMaxWidth().height(54.dp)
                ) {
                    Text("Next step", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. TRIP HEADER
            item {
                selectedSchedule?.let { schedule ->
                    TripHeader(schedule)
                }
            }

            // 2. CLASS LIST
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        ClassSelectionItem("First Class", 600000.0, "Available", currentSelectedClass == "first") { viewModel.setSelectedClass("first") }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFF3F4F6))
                        ClassSelectionItem("Business Class", 450000.0, "Available", currentSelectedClass == "business") { viewModel.setSelectedClass("business") }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFF3F4F6))
                        ClassSelectionItem("Premium Economy Class", 250000.0, "Available", currentSelectedClass == "economy") { viewModel.setSelectedClass("economy") }
                    }
                }
            }

            // 3. PASSENGER SELECTOR
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Passenger", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
                            Spacer(modifier = Modifier.width(12.dp))
                            Surface(color = Color(0xFFF3F4F6), shape = RoundedCornerShape(4.dp)) {
                                Text("Asisyah Sarah A", fontSize = 11.sp, color = SoftGray, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedButton(
                            onClick = { navController.navigate(Screen.PassengerList.route) },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(8.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, WhooshCrimson)
                        ) {
                            Text("Select Passenger", color = WhooshCrimson, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // 4. TERMS
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Ticket Detection & Cancel Condition", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "1. BA baby under three\n2. Adults 17 years of age or older\n3. The name and identity number must be in accordance with that contained in the identity certificate (KTP/Passport)...",
                        fontSize = 12.sp,
                        color = SoftGray,
                        lineHeight = 18.sp
                    )
                }
            }
            
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun TripHeader(schedule: ScheduleResponse) {
    val departTime = schedule.departureTime.split(" ").getOrNull(1)?.substring(0, 5) ?: "20:00"
    val arriveTime = schedule.arrivalTime.split(" ").getOrNull(1)?.substring(0, 5) ?: "20:47"

    Column(
        modifier = Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(12.dp)).padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Sun, 12 Apr 2026", fontSize = 12.sp, color = SoftGray)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccessTime, contentDescription = null, tint = SoftGray, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("47 m", fontSize = 12.sp, color = SoftGray)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(departTime, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                Text(schedule.departureStation.stationName, fontSize = 13.sp, color = SoftGray)
            }
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(schedule.train.trainCode, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
                Box(modifier = Modifier.width(60.dp).height(1.dp).background(SoftGray))
            }
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                Text(arriveTime, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                Text(schedule.arrivalStation.stationName, fontSize = 13.sp, color = SoftGray, textAlign = TextAlign.End)
            }
        }
    }
}

@Composable
fun ClassSelectionItem(name: String, price: Double, status: String, isSelected: Boolean, onClick: () -> Unit) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    Row(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = DarkSlate)
            Text(status, fontSize = 12.sp, color = SoftGray)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(currencyFormat.format(price), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhooshCrimson)
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onClick,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                modifier = Modifier.height(36.dp).width(80.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Book", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
