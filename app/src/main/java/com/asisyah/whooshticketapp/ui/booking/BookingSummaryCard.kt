package com.asisyah.whooshticketapp.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asisyah.whooshticketapp.api.ScheduleResponse
import com.asisyah.whooshticketapp.ui.theme.*

@Composable
fun BookingSummaryCard(schedule: ScheduleResponse?, passengerCount: Int, totalPrice: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Ringkasan Pesanan", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkSlate)
            Spacer(modifier = Modifier.height(12.dp))
            SummaryRow("Kereta", schedule?.train?.trainCode ?: "-")
            SummaryRow("Rute", "${schedule?.departureStation?.code} → ${schedule?.arrivalStation?.code}")
            SummaryRow("Penumpang", "$passengerCount orang")
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhooshCrimson)
                Text("Rp ${String.format("%,.0f", totalPrice)}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhooshCrimson)
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 12.sp, color = SoftGray)
        Text(value, fontSize = 12.sp, color = DarkSlate, fontWeight = FontWeight.Medium)
    }
}
