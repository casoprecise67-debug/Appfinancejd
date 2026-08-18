package com.example.appfinance.core.repository

import com.example.appfinance.core.model.User
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.flow.*

class AuthRepository {
    private val auth = Firebase.auth
    private val firestore = Firebase.firestore

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentUser: Flow<User?> = auth.authStateChanged
        .onStart { println("DEBUG: authStateChanged flow started") }
        .flatMapLatest { firebaseUser: FirebaseUser? ->
            println("DEBUG: FirebaseUser changed: ${firebaseUser?.uid}")
            if (firebaseUser == null) {
                flowOf(null)
            } else {
                firestore.collection("users").document(firebaseUser.uid)
                    .snapshots
                    .map { snapshot ->
                        val user = snapshot.data<User>()
                        println("DEBUG: User data from Firestore: $user")
                        user
                    }
                    .onStart { println("DEBUG: Firestore snapshots flow started for ${firebaseUser.uid}") }
            }
        }
        .onEach { println("DEBUG: currentUser emission: $it") }

    suspend fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
    }

    suspend fun signUp(email: String, password: String, name: String) {
        val result = auth.createUserWithEmailAndPassword(email, password)
        val user = result.user
        if (user != null) {
            val newUser = User(
                uid = user.uid,
                name = name,
                email = email,
                inviteCode = generateInviteCode()
            )
            firestore.collection("users").document(user.uid).set(newUser)
        }
    }

    private fun generateInviteCode(): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
        return (1..6).map { chars.random() }.joinToString("")
    }

    suspend fun linkPartner(inviteCode: String) {
        val currentUid = auth.currentUser?.uid ?: return
        
        val partnerQuery = firestore.collection("users")
            .where { "inviteCode" equalTo inviteCode }
            .get()

        val partnerDoc = partnerQuery.documents.firstOrNull() ?: throw Exception("Código inválido")
        val partnerUid = partnerDoc.id
        val coupleId = "${currentUid}_${partnerUid}"

        val batch = firestore.batch()
        batch.set(
            firestore.collection("users").document(currentUid), 
            mapOf("coupleId" to coupleId),
            merge = true
        )
        batch.set(
            firestore.collection("users").document(partnerUid), 
            mapOf("coupleId" to coupleId),
            merge = true
        )
        batch.commit()
    }
}
