package com.asisyah.whooshticketapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.asisyah.whooshticketapp.ui.theme.*

@Composable
fun ClassItem(
    className: String,
    price: String,
    status: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(className, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = DarkSlate)
            Text(status, fontSize = 11.sp, color = SoftGray)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(price, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhooshCrimson)
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = onClick,
                modifier = Modifier.width(72.dp).height(32.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) SoftGray else WhooshCrimson
                )
            ) {
                Text("Pilih", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.White)
            }
        }
    }
}