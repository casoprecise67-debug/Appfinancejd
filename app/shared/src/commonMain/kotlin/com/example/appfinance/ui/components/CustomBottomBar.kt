package com.example.appfinance.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.appfinance.ui.theme.VibrantPurple

@Composable
fun CustomBottomBar(
    currentTab: Int,
    onTabSelected: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(80.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Background
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
            color = Color.White,
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    selected = currentTab == 1,
                    icon = if (currentTab == 1) Icons.Default.BarChart else Icons.Outlined.BarChart,
                    onClick = { onTabSelected(1) },
                    modifier = Modifier.weight(1f)
                )
                BottomNavItem(
                    selected = currentTab == 2,
                    icon = if (currentTab == 2) Icons.Default.Wallet else Icons.Outlined.History,
                    onClick = { onTabSelected(2) },
                    modifier = Modifier.weight(1f)
                )
                
                // Space for the central FAB
                Spacer(modifier = Modifier.width(60.dp))

                BottomNavItem(
                    selected = false,
                    icon = Icons.Outlined.Wallet,
                    onClick = { },
                    modifier = Modifier.weight(1f)
                )
                BottomNavItem(
                    selected = currentTab == 3,
                    icon = if (currentTab == 3) Icons.Default.Person else Icons.Outlined.Person,
                    onClick = { onTabSelected(3) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Central Home Button (FAB)
        Box(
            modifier = Modifier
                .padding(bottom = 20.dp)
                .size(56.dp)
                .clip(CircleShape)
                .background(VibrantPurple)
                .align(Alignment.TopCenter),
            contentAlignment = Alignment.Center
        ) {
            IconButton(onClick = { onTabSelected(0) }) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun BottomNavItem(
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (selected) VibrantPurple else Color.Gray.copy(alpha = 0.6f),
            modifier = Modifier.size(28.dp)
        )
    }
}
