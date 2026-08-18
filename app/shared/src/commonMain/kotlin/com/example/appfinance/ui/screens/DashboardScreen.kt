package com.example.appfinance.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appfinance.core.model.Transaction
import com.example.appfinance.core.model.TransactionType
import com.example.appfinance.ui.theme.*
import com.example.appfinance.ui.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(viewModel: DashboardViewModel, onAddClick: () -> Unit) {
    val summary by viewModel.summary.collectAsState()
    val transactions by viewModel.transactions.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {
            item {
                HeaderSection(summary.balance)
            }
            
            item {
                QuickActionsCard(onAddClick)
            }
            
            item {
                PaymentListSection()
            }
            
            item {
                PromoSection()
            }

            item {
                Text(
                    "Recent Transactions",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            
            items(transactions) { transaction ->
                TransactionItem(transaction)
            }
            
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun HeaderSection(balance: Double) {
    val gradient = Brush.verticalGradient(
        colors = listOf(DeepPurple, PrimaryPurple)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(gradient)
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Profile Image Placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
            ) {
                Icon(
                    Icons.Default.Person,
                    null,
                    modifier = Modifier.align(Alignment.Center).size(32.dp),
                    tint = Color.White
                )
            }
            
            IconButton(
                onClick = {},
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.1f))
            ) {
                Icon(Icons.Outlined.Notifications, null, tint = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Available Balance",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.7f)
            )
            Text(
                "$ $balance",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 40.sp,
                    color = Color.White
                )
            )
        }
    }
}

@Composable
fun QuickActionsCard(onAddClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .offset(y = (-40).dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            QuickActionButton(Icons.Default.Wallet, "Top Up", onClick = onAddClick)
            QuickActionButton(Icons.AutoMirrored.Outlined.Send, "Send", onClick = {})
            QuickActionButton(Icons.Default.RequestQuote, "Request", onClick = {})
            QuickActionButton(Icons.Outlined.History, "History", onClick = {})
        }
    }
}

@Composable
fun QuickActionButton(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            icon,
            contentDescription = label,
            tint = VibrantPurple,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun PaymentListSection() {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            "Payment List",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))
        
        val items = listOf(
            PaymentCategory("Internet", Icons.Default.Wifi, CatInternet),
            PaymentCategory("Electricity", Icons.Default.Bolt, CatElectricity),
            PaymentCategory("Voucher", Icons.Default.ConfirmationNumber, CatVoucher),
            PaymentCategory("Assurance", Icons.Default.HealthAndSafety, CatAssurance),
            PaymentCategory("M Card", Icons.Default.CreditCard, CatCard),
            PaymentCategory("Bill", Icons.Default.Receipt, CatBill),
            PaymentCategory("Merchant", Icons.Default.Storefront, CatMerchant),
            PaymentCategory("More", Icons.Default.GridView, CatMore)
        )
        
        // 2x4 Grid
        Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
            for (row in 0 until 2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (col in 0 until 4) {
                        val index = row * 4 + col
                        if (index < items.size) {
                            CategoryItem(items[index])
                        }
                    }
                }
            }
        }
    }
}

data class PaymentCategory(val name: String, val icon: ImageVector, val color: Color)

@Composable
fun CategoryItem(category: PaymentCategory) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(70.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(category.color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(category.icon, null, tint = category.color, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            category.name,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            color = DarkText.copy(alpha = 0.8f)
        )
    }
}

@Composable
fun PromoSection() {
    Column(modifier = Modifier.padding(vertical = 24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Promo & Discount",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "See more",
                style = MaterialTheme.typography.labelMedium,
                color = VibrantPurple
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { PromoCard("Special Offer\nFor Today's Top Up", PrimaryPurple) }
            item { PromoCard("Save Up To\n50% On Bills", CatBill) }
        }
    }
}

@Composable
fun PromoCard(title: String, color: Color) {
    Surface(
        modifier = Modifier.width(280.dp).height(140.dp),
        shape = RoundedCornerShape(20.dp),
        color = color
    ) {
        Box(modifier = Modifier.padding(20.dp)) {
            Column {
                Text(
                    title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Get discount for every top up,\ntransfer and payments.",
                    color = Color.White.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    ListItem(
        headlineContent = { Text(transaction.description, fontWeight = FontWeight.SemiBold) },
        supportingContent = { Text(transaction.category, style = MaterialTheme.typography.bodySmall) },
        leadingContent = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    if (transaction.type == TransactionType.INCOME) Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                    contentDescription = null,
                    tint = if (transaction.type == TransactionType.INCOME) IncomeGreen else ExpenseRed
                )
            }
        },
        trailingContent = {
            val color = if (transaction.type == TransactionType.INCOME) IncomeGreen else ExpenseRed
            Text(
                text = "${if (transaction.type == TransactionType.INCOME) "+" else "-"} $ ${transaction.amount}",
                color = color,
                fontWeight = FontWeight.Bold
            )
        },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}
