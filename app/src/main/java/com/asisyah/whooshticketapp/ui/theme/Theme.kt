package com.asisyah.whooshticketapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = WhooshCrimson,
    secondary = WhooshCrimsonLight,
    background = BackgroundLight,
    surface = White,
    onPrimary = White,
    onBackground = DarkSlate,
    onSurface = DarkSlate
)

@Composable
fun WhooshTicketAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Kita paksakan menggunakan LightColorScheme agar tampilan selalu bersih dan elegan sesuai desain
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}