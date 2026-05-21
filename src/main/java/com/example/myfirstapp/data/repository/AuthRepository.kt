package com.example.myfirstapp.data.repository

import com.google.firebase.auth.FirebaseAuth

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {
                    onResult(true, "Success")
                } else {
                    onResult(false, it.exception?.message ?: "Error")
                }
            }
    }

    fun register(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {
                    onResult(true, "Registered")
                } else {
                    onResult(false, it.exception?.message ?: "Error")
                }
            }
    }
}