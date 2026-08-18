package com.example.appfinance.core.model

import kotlinx.serialization.Serializable

enum class TransactionType {
    INCOME, EXPENSE
}

@Serializable
data class Transaction(
    val id: String = "",
    val description: String = "",
    val amount: Double = 0.0,
    val date: Long = 0L,
    val category: String = "Geral",
    val type: TransactionType = TransactionType.EXPENSE,
    val userId: String = "",
    val coupleId: String = ""
)
