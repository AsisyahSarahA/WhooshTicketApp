package com.asisyah.whooshticketapp.ui.seat

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.api.RetrofitClient
import com.asisyah.whooshticketapp.api.SeatResponse
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatSelectionScreen(
    navController: NavController,
    viewModel: BookingViewModel,
    scheduleId: Int
) {
    val context = LocalContext.current
    var allSeats by remember { mutableStateOf<List<SeatResponse>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    
    val selectedClass by viewModel.selectedClass.collectAsState()
    val selectedSeats by viewModel.selectedSeats.collectAsState()

    LaunchedEffect(Unit) {
        try {
            val response = RetrofitClient.instance.getAvailableSeats(scheduleId)
            if (response.isSuccessful) {
                allSeats = response.body() ?: emptyList()
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Gagal memuat kursi", Toast.LENGTH_SHORT).show()
        } finally {
            isLoading = false
        }
    }

    val filteredSeats = allSeats.filter { it.seatClass.lowercase() == selectedClass.lowercase() }
    
    val rows = filteredSeats.groupBy { 
        it.seatNumber.filter { c -> c.isDigit() }.toIntOrNull() ?: 0 
    }.toSortedMap()

    Scaffold(
        containerColor = Color(0xFFF1F4F9),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Select carriage seat", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = WhooshCrimson)
            )
        },
        bottomBar = {
            Surface(color = Color.White, shadowElevation = 8.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        val total = (viewModel.selectedSchedule.value?.price ?: 0.0) * selectedSeats.size
                        Text("Selected: ${selectedSeats.size}", fontSize = 13.sp, color = SoftGray)
                        Text(
                            "Rp ${String.format(Locale("id", "ID"), "%,.0f", total)}", 
                            fontSize = 18.sp, 
                            fontWeight = FontWeight.Bold, 
                            color = WhooshCrimson
                        )
                    }
                    Button(
                        onClick = { 
                            if (selectedSeats.isEmpty()) {
                                Toast.makeText(context, "Pilih minimal 1 kursi!", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                            navController.navigate(Screen.PassengerInput.route)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                        modifier = Modifier.height(48.dp).width(120.dp)
                    ) {
                        Text("Submit", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SeatLegendComp("Available", Color.White, border = WhooshCrimson.copy(alpha = 0.3f))
                SeatLegendComp("Selected", WhooshCrimson, border = null)
                SeatLegendComp("Sold", Color(0xFFF3F4F6), border = null)
            }

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = WhooshCrimson)
                }
            } else {
                Card(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "Class: ${selectedClass.uppercase()}", 
                            fontSize = 14.sp, 
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        
                        Box(modifier = Modifier.fillMaxSize()) {
                            Column(
                                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rows.forEach { (rowNum, seatsInRow) ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = rowNum.toString().padStart(2, '0'), 
                                            fontSize = 12.sp, 
                                            color = SoftGray,
                                            modifier = Modifier.width(24.dp)
                                        )
                                        
                                        val cols = seatsInRow.sortedBy { it.seatNumber.last() }
                                        
                                        cols.forEachIndexed { index, seat ->
                                            if (selectedClass.lowercase() == "business" && index == 2) {
                                                Spacer(modifier = Modifier.width(20.dp))
                                            } else if (selectedClass.lowercase() == "economy" && index == 3) {
                                                Spacer(modifier = Modifier.width(20.dp))
                                            }

                                            val isSelected = selectedSeats.any { it.seatId == seat.seatId }
                                            SeatItemComp(
                                                seat = seat,
                                                isSelected = isSelected,
                                                onToggle = {
                                                    if (isSelected) viewModel.removeSeat(seat.seatId)
                                                    else viewModel.addSeat(seat)
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SeatLegendComp(label: String, color: Color, border: Color?) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(color)
                .then(if (border != null) Modifier.border(1.dp, border, RoundedCornerShape(4.dp)) else Modifier)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(label, fontSize = 12.sp, color = DarkSlate)
    }
}

@Composable
fun SeatItemComp(seat: SeatResponse, isSelected: Boolean, onToggle: () -> Unit) {
    val isAvailable = seat.isAvailable
    val bgColor = when {
        isSelected -> WhooshCrimson
        !isAvailable -> Color(0xFFF3F4F6)
        else -> Color.White
    }
    val contentColor = when {
        isSelected -> Color.White
        !isAvailable -> SoftGray
        else -> WhooshCrimson
    }
    val borderColor = if (!isSelected && isAvailable) WhooshCrimson.copy(alpha = 0.3f) else Color.Transparent

    Box(
        modifier = Modifier
            .size(width = 44.dp, height = 48.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(6.dp))
            .clickable(enabled = isAvailable) { onToggle() },
        contentAlignment = Alignment.Center
    ) {
        if (isAvailable) {
            Text(
                text = seat.seatNumber.last().toString(), 
                fontSize = 13.sp, 
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        } else {
            Icon(Icons.Default.Close, contentDescription = null, tint = SoftGray, modifier = Modifier.size(16.dp))
        }
    }
}
