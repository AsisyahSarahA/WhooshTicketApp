package com.asisyah.whooshticketapp.ui.seat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asisyah.whooshticketapp.api.SeatResponse
import com.asisyah.whooshticketapp.ui.theme.WhooshCrimson

@Composable
fun SeatGrid(
    seats: List<SeatResponse>,
    selectedSeatIds: List<Int>,
    onSeatClick: (SeatResponse) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        seats.chunked(5).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                row.forEach { seat ->
                    val isSelected = selectedSeatIds.contains(seat.seatId)
                    val bgColor = when {
                        !seat.isAvailable -> Color(0xFFBDBDBD)
                        isSelected -> WhooshCrimson
                        else -> Color(0xFFE8F5E9)
                    }
                    val textColor = if (seat.isAvailable) Color.White else Color(0xFF757575)

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(bgColor)
                            .let { mod ->
                                if (seat.isAvailable) mod.clickable { onSeatClick(seat) } else mod
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            seat.seatNumber.split("-").lastOrNull() ?: "",
                            color = textColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                // Fill remaining space if row < 5
                repeat(5 - row.size) {
                    Spacer(modifier = Modifier.weight(1f).aspectRatio(1f))
                }
            }
        }
    }
}
