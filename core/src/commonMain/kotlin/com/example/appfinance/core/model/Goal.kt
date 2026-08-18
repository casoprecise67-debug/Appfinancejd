package com.example.appfinance.core.model

import kotlinx.serialization.Serializable

@Serializable
data class Goal(
    val id: String = "",
    val title: String = "",
    val targetAmount: Double = 0.0,
    val currentAmount: Double = 0.0,
    val deadline: Long? = null,
    val coupleId: String = ""
)
