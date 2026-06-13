package com.asisyah.whooshticketapp.ui.booking

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel
import com.asisyah.whooshticketapp.viewmodel.PassengerData
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerInputScreen(navController: NavController, viewModel: BookingViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val selectedSeats by viewModel.selectedSeats.collectAsState()
    val selectedSchedule by viewModel.selectedSchedule.collectAsState()

    // State untuk input penumpang (dinamis sesuai jumlah kursi)
    var passengerInputs by remember { mutableStateOf<List<Pair<String, String>>>(selectedSeats.map { "" to "" }) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Data Penumpang", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WhooshCrimson)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            selectedSeats.forEachIndexed { index, seat ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Kursi: ${seat.seatNumber} (${seat.seatClass})", fontWeight = FontWeight.Bold, color = WhooshCrimson)
                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = passengerInputs.getOrElse(index) { "" to "" }.first,
                            onValueChange = { newName ->
                                val newList = passengerInputs.toMutableList()
                                if (index < newList.size) {
                                    newList[index] = newName to newList[index].second
                                    passengerInputs = newList
                                }
                            },
                            label = { Text("Nama Lengkap") },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = WhooshCrimson)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = passengerInputs.getOrElse(index) { "" to "" }.second,
                            onValueChange = { newId ->
                                val newList = passengerInputs.toMutableList()
                                if (index < newList.size) {
                                    newList[index] = newList[index].first to newId
                                    passengerInputs = newList
                                }
                            },
                            label = { Text("No. KTP / Identitas") },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = WhooshCrimson)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val isValid = passengerInputs.all { it.first.isNotBlank() && it.second.isNotBlank() }
                    if (!isValid) {
                        Toast.makeText(context, "Lengkapi semua data penumpang!", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    val passengers = selectedSeats.mapIndexed { index, seat ->
                        PassengerData(
                            fullName = passengerInputs[index].first,
                            idNumber = passengerInputs[index].second,
                            seatId = seat.seatId
                        )
                    }
                    viewModel.setPassengers(passengers)
                    navController.navigate(Screen.Summary.route)
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Lanjut ke Ringkasan", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
