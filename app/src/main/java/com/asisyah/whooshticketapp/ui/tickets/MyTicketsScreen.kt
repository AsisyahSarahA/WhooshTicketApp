package com.asisyah.whooshticketapp.ui.tickets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.asisyah.whooshticketapp.navigation.Screen
import com.asisyah.whooshticketapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTicketsScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(1) } // 0: Unpaid, 1: Paid, 2: History
    val tabs = listOf("Unpaid", "Paid", "History")

    Scaffold(
        containerColor = Color(0xFFF8F9FA),
        topBar = {
            Column(modifier = Modifier.background(Color.White)) {
                CenterAlignedTopAppBar(
                    title = { Text("My Tickets", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkSlate) },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
                )
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = Color.White,
                    contentColor = WhooshCrimson,
                    indicator = { tabPositions ->
                        TabRowDefaults.Indicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = WhooshCrimson
                        )
                    },
                    divider = {}
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { 
                                Text(
                                    title, 
                                    fontSize = 14.sp, 
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedTab == index) WhooshCrimson else SoftGray
                                ) 
                            }
                        )
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home", fontSize = 11.sp) },
                    selected = false,
                    onClick = { navController.navigate(Screen.Home.route) },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ConfirmationNumber, contentDescription = null) },
                    label = { Text("My Tickets", fontSize = 11.sp) },
                    selected = true,
                    onClick = { },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = WhooshCrimson, selectedTextColor = WhooshCrimson, indicatorColor = WhooshCrimson.copy(alpha = 0.1f))
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Me", fontSize = 11.sp) },
                    selected = false,
                    onClick = { navController.navigate(Screen.Me.route) },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = SoftGray, unselectedTextColor = SoftGray)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Content based on tab
            if (selectedTab == 1) { // Paid Tab
                Image(
                    painter = androidx.compose.ui.res.painterResource(id = android.R.drawable.ic_menu_search), // Placeholder
                    contentDescription = null,
                    modifier = Modifier.size(120.dp),
                    alpha = 0.3f
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("No Data", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = SoftGray)
            } else {
                Text("Content for ${tabs[selectedTab]} Coming Soon", color = SoftGray)
            }
        }
    }
}
