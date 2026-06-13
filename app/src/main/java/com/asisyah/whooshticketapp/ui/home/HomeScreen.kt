package com.asisyah.whooshticketapp.ui.home

import android.app.DatePickerDialog
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.api.RetrofitClient
import com.asisyah.whooshticketapp.api.StationResponse
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var stations by remember { mutableStateOf<List<StationResponse>>(emptyList()) }
    var showFromStationDialog by remember { mutableStateOf(false) }
    var showToStationDialog by remember { mutableStateOf(false) }

    var selectedFrom by remember { mutableStateOf<StationResponse?>(null) }
    var selectedTo by remember { mutableStateOf<StationResponse?>(null) }
    var departureDate by remember { mutableStateOf(Calendar.getInstance()) }
    var passengerCount by remember { mutableStateOf(1) }

    val dateFormat = SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault())
    val formattedDate = remember(departureDate) { dateFormat.format(departureDate.time) }

    LaunchedEffect(Unit) {
        try {
            val response = RetrofitClient.instance.getStations()
            if (response.isSuccessful) {
                stations = response.body() ?: emptyList()
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Gagal memuat data stasiun", Toast.LENGTH_SHORT).show()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA))) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 90.dp)
        ) {
            // 1. HERO BANNER
            item {
                HeroBanner()
            }

            // 2. SEARCH CARD (Overlapping)
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .offset(y = (-40).dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(12.dp, RoundedCornerShape(24.dp)),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            // From - To Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("From", fontSize = 12.sp, color = SoftGray)
                                    Text(
                                        text = selectedFrom?.stationName ?: "Pilih Stasiun",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkSlate,
                                        modifier = Modifier.clickable { showFromStationDialog = true }
                                    )
                                }
                                
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFF3F4F6))
                                        .clickable {
                                            val temp = selectedFrom
                                            selectedFrom = selectedTo
                                            selectedTo = temp
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.SwapHoriz, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(20.dp))
                                }

                                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                                    Text("To", fontSize = 12.sp, color = SoftGray)
                                    Text(
                                        text = selectedTo?.stationName ?: "Pilih Stasiun",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkSlate,
                                        textAlign = TextAlign.End,
                                        modifier = Modifier.clickable { showToStationDialog = true }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(20.dp))
                            HorizontalDivider(color = Color(0xFFF3F4F6))
                            Spacer(modifier = Modifier.height(20.dp))

                            // Date Section
                            Text("Departure", fontSize = 12.sp, color = SoftGray)
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable {
                                    showDatePicker(context) { departureDate = it }
                                },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = formattedDate,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkSlate,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(Icons.Outlined.CalendarToday, contentDescription = null, tint = SoftGray, modifier = Modifier.size(20.dp))
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Search Button
                            Button(
                                onClick = {
                                    if (selectedFrom == null || selectedTo == null) {
                                        Toast.makeText(context, "Pilih stasiun asal dan tujuan!", Toast.LENGTH_SHORT).show()
                                        return@Button
                                    }
                                    val apiDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                                    val formattedDateForApi = apiDateFormat.format(departureDate.time)
                                    navController.navigate("${Screen.ScheduleList.route}/${selectedFrom!!.stationId}/${selectedTo!!.stationId}/$formattedDateForApi")
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                                modifier = Modifier.fillMaxWidth().height(54.dp)
                            ) {
                                Text("Search", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Halim -- Tegalluar", fontSize = 11.sp, color = SoftGray)
                                Text("Tegalluar -- Halim", fontSize = 11.sp, color = SoftGray)
                                Spacer(modifier = Modifier.weight(1f))
                                Text("Clear", fontSize = 11.sp, color = WhooshCrimson, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }

            // 3. NOTICE
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .offset(y = (-20).dp)
                        .background(Color(0xFFFFF1F2), RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.VolumeUp, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Please check your travel schedule again. The process of giving p...",
                        fontSize = 12.sp,
                        color = DarkSlate,
                        maxLines = 1
                    )
                }
            }

            // 4. RAILWAY REGULATIONS
            item {
                Column(modifier = Modifier.padding(16.dp).offset(y = (-10).dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Railway regulations", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                        Text("More", fontSize = 12.sp, color = WhooshCrimson)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    RegulationItemComp(
                        title = "Whoosh and Feeder Train Schedule",
                        desc = "Whoosh High Speed Railway schedule and integration with Feeder Trains",
                        icon = Icons.Default.DirectionsRailway
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    RegulationItemComp(
                        title = "Refund / Reschedule",
                        desc = "Refund / Reschedule policies",
                        icon = Icons.Default.Refresh
                    )
                }
            }
        }

        // BOTTOM NAVIGATION
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 8.dp,
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
        ) {
            NavigationBarItem(
                icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                label = { Text("Home", fontSize = 12.sp) },
                selected = true,
                onClick = { },
                colors = NavigationBarItemDefaults.colors(selectedIconColor = WhooshCrimson, selectedTextColor = WhooshCrimson, indicatorColor = WhooshCrimson.copy(alpha = 0.1f))
            )
            NavigationBarItem(
                icon = { Icon(Icons.Filled.ConfirmationNumber, contentDescription = "My Tickets") },
                label = { Text("My Tickets", fontSize = 12.sp) },
                selected = false,
                onClick = { navController.navigate(Screen.MyTickets.route) },
                colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
            )
            NavigationBarItem(
                icon = { Icon(Icons.Filled.Person, contentDescription = "Me") },
                label = { Text("Me", fontSize = 12.sp) },
                selected = false,
                onClick = { navController.navigate(Screen.Me.route) },
                colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
            )
        }
    }

    if (showFromStationDialog) {
        StationSelectionDialog(
            stations = stations,
            title = "Select Departure Station",
            onStationSelected = { selectedFrom = it; showFromStationDialog = false },
            onDismiss = { showFromStationDialog = false }
        )
    }
    if (showToStationDialog) {
        StationSelectionDialog(
            stations = stations,
            title = "Select Arrival Station",
            onStationSelected = { selectedTo = it; showToStationDialog = false },
            onDismiss = { showToStationDialog = false }
        )
    }
}

@Composable
fun StationSelectionDialog(
    stations: List<StationResponse>,
    title: String,
    onStationSelected: (StationResponse) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
        text = {
            if (stations.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                    Text("Stasiun tidak ditemukan. Pastikan sudah menjalankan seeder backend.", color = SoftGray, fontSize = 12.sp, textAlign = TextAlign.Center)
                }
            } else {
                LazyColumn(modifier = Modifier.height(300.dp)) {
                    items(stations) { station ->
                        Row(
                            modifier = Modifier.fillMaxWidth().clickable { onStationSelected(station) }.padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Place, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(station.stationName, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = DarkSlate)
                                Text(station.city, fontSize = 12.sp, color = SoftGray)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } },
        shape = RoundedCornerShape(24.dp)
    )
}

fun showDatePicker(context: Context, onDateSelected: (Calendar) -> Unit) {
    val calendar = Calendar.getInstance()
    DatePickerDialog(
        context,
        { _, year, month, day ->
            val result = Calendar.getInstance()
            result.set(year, month, day)
            onDateSelected(result)
        },
        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)
    ).show()
}

@Composable
fun HeroBanner() {
    Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
        // Red Gradient Background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(WhooshCrimson, Color(0xFF990011))
                    )
                )
        )
        
        Column(modifier = Modifier.padding(24.dp).padding(top = 20.dp)) {
            Text("CONNECTING", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
            Text("SHARING", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
            Text("GROWTH", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
        }

        // Placeholder for Train Image
        Icon(
            Icons.Default.Train,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.15f),
            modifier = Modifier.size(180.dp).align(Alignment.BottomEnd).offset(x = 20.dp, y = 20.dp)
        )
    }
}

@Composable
fun RegulationItemComp(title: String, desc: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(48.dp).background(WhooshCrimson.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                Text(desc, fontSize = 11.sp, color = SoftGray, maxLines = 2)
            }
        }
    }
}
