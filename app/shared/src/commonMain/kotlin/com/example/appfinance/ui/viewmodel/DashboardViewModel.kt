package com.example.appfinance.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appfinance.Di
import com.example.appfinance.core.model.Goal
import com.example.appfinance.core.model.Transaction
import com.example.appfinance.core.model.TransactionType
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class DashboardViewModel(private val coupleId: String) : ViewModel() {
    private val financeRepository = Di.financeRepository

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions

    private val _goals = MutableStateFlow<List<Goal>>(emptyList())
    val goals: StateFlow<List<Goal>> = _goals

    private val _summary = MutableStateFlow(FinanceSummary())
    val summary: StateFlow<FinanceSummary> = _summary

    init {
        loadData()
    }

    private fun loadData() {
        financeRepository.getTransactions(coupleId)
            .onEach { list: List<Transaction> ->
                _transactions.value = list
                calculateSummary(list)
            }
            .launchIn(viewModelScope)

        financeRepository.getGoals(coupleId)
            .onEach { list: List<Goal> ->
                _goals.value = list
            }
            .launchIn(viewModelScope)
    }

    private fun calculateSummary(list: List<Transaction>) {
        val totalIn = list.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val totalOut = list.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        
        // Simple projection: if they continue spending like this, 
        // they will have (current_balance - average_daily_spending * remaining_days)
        // For now, let's just show current state.
        
        _summary.value = FinanceSummary(
            totalIncome = totalIn,
            totalExpense = totalOut,
            balance = totalIn - totalOut
        )
    }

    fun addTransaction(description: String, amount: Double, type: TransactionType) {
        viewModelScope.launch {
            val transaction = Transaction(
                id = "", // Firestore generates this
                description = description,
                amount = amount,
                type = type,
                date = 0L, // Should use actual timestamp
                coupleId = coupleId
            )
            financeRepository.addTransaction(transaction)
        }
    }
}

data class FinanceSummary(
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val balance: Double = 0.0
)
