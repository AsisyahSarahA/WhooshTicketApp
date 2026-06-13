package com.asisyah.whooshticketapp.ui.passenger

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerListScreen(navController: NavController, viewModel: BookingViewModel) {
    val passengers by viewModel.passengers.collectAsState()

    Scaffold(
        containerColor = Color(0xFFF1F4F9),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Passenger", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkSlate) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back", tint = DarkSlate)
                    }
                },
                actions = {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Text("Done", color = WhooshCrimson, fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // 1. Info Header
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFF1F2)).padding(12.dp)) {
                Text("1/15 ( Up to 15 passengers can be added)", fontSize = 13.sp, color = WhooshCrimson)
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // 2. Add Button
                item {
                    OutlinedButton(
                        onClick = { navController.navigate(Screen.PassengerDetail.route) },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, WhooshCrimson)
                    ) {
                        Icon(Icons.Default.AddCircleOutline, contentDescription = null, tint = WhooshCrimson)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add Passenger", color = WhooshCrimson, fontWeight = FontWeight.Bold)
                    }
                }

                // 3. Passenger List
                items(passengers) { p ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = true,
                                onCheckedChange = { },
                                colors = CheckboxDefaults.colors(checkedColor = WhooshCrimson)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(p.fullName, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(color = Color(0xFFF3F4F6), shape = RoundedCornerShape(4.dp)) {
                                        Text("Adult", fontSize = 9.sp, color = SoftGray, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                                    }
                                }
                                Text("Identity No. ${p.idNumber.take(4)}****${p.idNumber.takeLast(2)}", fontSize = 13.sp, color = SoftGray)
                            }
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.Edit, contentDescription = null, tint = DarkSlate, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
