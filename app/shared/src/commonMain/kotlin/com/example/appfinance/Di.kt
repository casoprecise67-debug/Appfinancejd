package com.example.appfinance

import com.example.appfinance.core.repository.AuthRepository
import com.example.appfinance.core.repository.FinanceRepository

object Di {
    val authRepository by lazy { AuthRepository() }
    val financeRepository by lazy { FinanceRepository() }
}
