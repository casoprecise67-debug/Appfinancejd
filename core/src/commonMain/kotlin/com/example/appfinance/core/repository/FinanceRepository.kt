package com.example.appfinance.core.repository

import com.example.appfinance.core.model.Transaction
import com.example.appfinance.core.model.Goal
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.QuerySnapshot
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FinanceRepository {
    private val firestore = Firebase.firestore

    fun getTransactions(coupleId: String): Flow<List<Transaction>> {
        return firestore.collection("transactions")
            .where { "coupleId" equalTo coupleId }
            .snapshots
            .map { querySnapshot ->
                querySnapshot.documents.map { it.data<Transaction>() }
            }
    }

    suspend fun addTransaction(transaction: Transaction) {
        firestore.collection("transactions").add(transaction)
    }

    fun getGoals(coupleId: String): Flow<List<Goal>> {
        return firestore.collection("goals")
            .where { "coupleId" equalTo coupleId }
            .snapshots
            .map { querySnapshot ->
                querySnapshot.documents.map { it.data<Goal>() }
            }
    }

    suspend fun addGoal(goal: Goal) {
        firestore.collection("goals").add(goal)
    }
}
