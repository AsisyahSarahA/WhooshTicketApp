package com.asisyah.whooshticketapp.ui.payment

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun PaymentScreen(navController: NavController, snapToken: String) {
    val paymentUrl = "https://app.sandbox.midtrans.com/snap/v2/vtweb/$snapToken"
    var paymentFinished by remember { mutableStateOf(false) }

    BackHandler(enabled = !paymentFinished) {
        // Prevent back while payment in progress
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pembayaran", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Home", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WhooshCrimson)
            )
        }
    ) { padding ->
        if (paymentFinished) {
            // Success UI
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF4CAF50),
                    modifier = Modifier.size(80.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Pembayaran Berhasil!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkSlate
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "E-Ticket telah dikirim ke akun Anda",
                    fontSize = 13.sp,
                    color = SoftGray,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WhooshCrimson)
                ) {
                    Text("Kembali ke Beranda", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        } else {
            // WebView Midtrans
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        webViewClient = object : WebViewClient() {
                            override fun onPageFinished(view: WebView?, url: String?) {
                                super.onPageFinished(view, url)
                                // Deteksi jika user kembali dari pembayaran (bisa di-customize)
                                if (url?.contains("finish") == true || url?.contains("result") == true) {
                                    paymentFinished = true
                                }
                            }
                        }
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        loadUrl(paymentUrl)
                    }
                },
                modifier = Modifier.fillMaxSize().padding(padding)
            )
        }
    }
}