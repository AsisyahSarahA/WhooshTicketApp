package com.asisyah.whooshticketapp.ui.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asisyah.whooshticketapp.api.ScheduleResponse
import com.asisyah.whooshticketapp.ui.theme.*
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ScheduleCard(
    schedule: ScheduleResponse,
    onClick: (ScheduleResponse) -> Unit
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    val departTime = schedule.departureTime.split(" ").getOrNull(1)?.substring(0, 5) ?: "--:--"
    val arriveTime = schedule.arrivalTime.split(" ").getOrNull(1)?.substring(0, 5) ?: "--:--"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(schedule) },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Time & Price
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = departTime,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkSlate
                        )
                        Text(
                            text = " WIB",
                            fontSize = 9.sp,
                            color = WhooshCrimson,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                    Text(
                        text = schedule.departureStation.code,
                        fontSize = 11.sp,
                        color = SoftGray,
                        fontWeight = FontWeight.Medium
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = schedule.train.trainCode,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkSlate
                    )
                    Text(
                        text = "47m",
                        fontSize = 9.sp,
                        color = SoftGray
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = arriveTime,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkSlate
                        )
                        Text(
                            text = " WIB",
                            fontSize = 9.sp,
                            color = WhooshCrimson,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                    Text(
                        text = schedule.arrivalStation.code,
                        fontSize = 11.sp,
                        color = SoftGray,
                        fontWeight = FontWeight.Medium
                    )
                }

                Text(
                    text = currencyFormat.format(schedule.price),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = WhooshCrimson
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            androidx.compose.material3.HorizontalDivider(
                color = SoftGray.copy(alpha = 0.2f),
                thickness = 0.5.dp
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Stations
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF00BFFF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("F", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = schedule.departureStation.stationName,
                        fontSize = 11.sp,
                        color = DarkSlate
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(WhooshCrimson),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("T", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = schedule.arrivalStation.stationName,
                        fontSize = 11.sp,
                        color = DarkSlate,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
