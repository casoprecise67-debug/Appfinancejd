package com.example.appfinance

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appfinance.ui.components.CustomBottomBar
import com.example.appfinance.ui.screens.*
import com.example.appfinance.ui.theme.AppTheme
import com.example.appfinance.ui.theme.BackgroundColor
import com.example.appfinance.ui.viewmodel.DashboardViewModel
import com.example.appfinance.ui.viewmodel.LoginViewModel

@Composable
fun App() {
    AppTheme {
        val authRepository = Di.authRepository
        val user by authRepository.currentUser.collectAsState(null)
        
        LaunchedEffect(user) {
            println("DEBUG: App Composable - user state updated: $user")
        }

        if (user == null) {
            val loginViewModel: LoginViewModel = viewModel { LoginViewModel() }
            LoginScreen(loginViewModel)
        } else {
            val coupleId = user?.coupleId
            if (coupleId == null) {
                PairingScreen(user?.inviteCode ?: "---")
            } else {
                MainContainer(coupleId)
            }
        }
    }
}

@Composable
fun MainContainer(coupleId: String) {
    var currentTab by remember { mutableStateOf(0) }
    var showEntryForm by remember { mutableStateOf(false) }
    val dashboardViewModel: DashboardViewModel = viewModel { DashboardViewModel(coupleId) }

    if (showEntryForm) {
        EntryFormScreen(
            viewModel = dashboardViewModel,
            onDismiss = { showEntryForm = false }
        )
    } else {
        Scaffold(
            containerColor = BackgroundColor,
            bottomBar = {
                CustomBottomBar(
                    currentTab = currentTab,
                    onTabSelected = { currentTab = it }
                )
            }
        ) { padding ->
            Surface(
                modifier = androidx.compose.ui.Modifier.padding(padding),
                color = BackgroundColor
            ) {
                when (currentTab) {
                    0 -> DashboardScreen(
                        viewModel = dashboardViewModel,
                        onAddClick = { showEntryForm = true }
                    )
                    1 -> GoalsScreen(viewModel = dashboardViewModel)
                    2 -> Text("History Screen Coming Soon")
                    3 -> Text("Profile Screen Coming Soon")
                }
            }
        }
    }
}
