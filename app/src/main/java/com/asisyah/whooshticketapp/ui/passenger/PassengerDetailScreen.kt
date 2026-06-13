package com.asisyah.whooshticketapp.ui.passenger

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.ui.theme.*
import com.asisyah.whooshticketapp.viewmodel.BookingViewModel
import com.asisyah.whooshticketapp.viewmodel.PassengerData
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerDetailScreen(navController: NavController, viewModel: BookingViewModel) {
    var gender by remember { mutableStateOf("Male") }
    var dateOfBirth by remember { mutableStateOf("") }
    var passengerType by remember { mutableStateOf("Adult") }
    var discountType by remember { mutableStateOf("none") }
    var country by remember { mutableStateOf("Indonesia") }
    var documentType by remember { mutableStateOf("Identity No.") }
    var idCard by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("31 Dec 2099") }
    var whatsApp by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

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
                    TextButton(onClick = { /* Save action */ }) {
                        Text("Done", color = WhooshCrimson, fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Personal Information
            item {
                SectionHeader("Personal Information")
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        FormRow("Gender") {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = gender == "Male", onClick = { gender = "Male" }, colors = RadioButtonDefaults.colors(selectedColor = WhooshCrimson))
                                Text("Male", fontSize = 14.sp)
                                Spacer(modifier = Modifier.width(16.dp))
                                RadioButton(selected = gender == "Female", onClick = { gender = "Female" }, colors = RadioButtonDefaults.colors(selectedColor = WhooshCrimson))
                                Text("Female", fontSize = 14.sp)
                            }
                        }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        FormRow("Date of birth", true, dateOfBirth.ifEmpty { "Please select a date of birth" }) { }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        FormRow("Passenger Type", true, passengerType) { }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        FormRow("Discount type", true, discountType) { }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        FormRow("Country/Region", true, country) { }
                    }
                }
            }

            // 2. Certificate Information
            item {
                SectionHeader("Certificate Information")
                Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFF1F2), RoundedCornerShape(8.dp)).padding(12.dp)) {
                    Text("The input information must be consistent with the certificate information.", fontSize = 12.sp, color = WhooshCrimson)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        FormRow("Document Type", true, documentType) { }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CreditCard, contentDescription = null, tint = WhooshCrimson, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("ID Card", fontSize = 14.sp, color = DarkSlate, modifier = Modifier.weight(1f))
                            TextField(
                                value = idCard,
                                onValueChange = { idCard = it },
                                placeholder = { Text("Please enter your ID card", fontSize = 14.sp, color = SoftGray) },
                                colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                                modifier = Modifier.width(180.dp),
                                textStyle = androidx.compose.ui.text.TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.End, fontSize = 14.sp)
                            )
                        }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Name", fontSize = 14.sp, color = DarkSlate, modifier = Modifier.weight(1f))
                            TextField(
                                value = name,
                                onValueChange = { name = it },
                                placeholder = { Text("Enter your name on ID Card", fontSize = 14.sp, color = SoftGray) },
                                colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                                modifier = Modifier.width(180.dp),
                                textStyle = androidx.compose.ui.text.TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.End, fontSize = 14.sp)
                            )
                        }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        FormRow("Expiry Date", true, expiryDate) { }
                    }
                }
            }

            // 3. Contact Information
            item {
                SectionHeader("Contact Information")
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("WhatsApp", fontSize = 14.sp, color = DarkSlate, modifier = Modifier.weight(1f))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = Color(0xFFF3F4F6), shape = RoundedCornerShape(4.dp)) {
                                    Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text("🇮🇩", fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("62", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                TextField(
                                    value = whatsApp,
                                    onValueChange = { whatsApp = it },
                                    placeholder = { Text("Please enter WhatsApp", fontSize = 14.sp, color = SoftGray) },
                                    colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                                    modifier = Modifier.width(140.dp),
                                    textStyle = androidx.compose.ui.text.TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.End, fontSize = 14.sp)
                                )
                            }
                        }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("E-mail", fontSize = 14.sp, color = DarkSlate, modifier = Modifier.weight(1f))
                            TextField(
                                value = email,
                                onValueChange = { email = it },
                                placeholder = { Text("Please enter your email address", fontSize = 14.sp, color = SoftGray) },
                                colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                                modifier = Modifier.width(200.dp),
                                textStyle = androidx.compose.ui.text.TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.End, fontSize = 14.sp)
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        if (name.isNotEmpty() && idCard.isNotEmpty()) {
                            viewModel.addPassenger(PassengerData(name, idCard, 0, gender, dateOfBirth))
                            navController.popBackStack()
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson),
                    modifier = Modifier.fillMaxWidth().height(54.dp)
                ) {
                    Text("Submit", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.width(4.dp).height(16.dp).background(WhooshCrimson))
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
    }
}

@Composable
fun FormRow(label: String, clickable: Boolean = false, value: String = "", content: @Composable () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp).let { if (clickable) it.clickable { } else it },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("* $label", fontSize = 14.sp, color = DarkSlate)
        if (value.isNotEmpty() || clickable) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(value, fontSize = 14.sp, color = if (value.contains("Please")) SoftGray else DarkSlate)
                if (clickable) Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = SoftGray)
            }
        } else {
            content()
        }
    }
}
