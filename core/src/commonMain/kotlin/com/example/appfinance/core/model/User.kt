package com.example.appfinance.core.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val coupleId: String? = null,
    val inviteCode: String? = null
)
