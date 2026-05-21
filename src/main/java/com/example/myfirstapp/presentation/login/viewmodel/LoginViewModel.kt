package com.example.myfirstapp.presentation.login.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myfirstapp.data.repository.AuthRepository

class LoginViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    var message = mutableStateOf("")

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        repository.login(email, password) { success, result ->

            message.value = result

            if (success) {
                onSuccess()
            }
        }
    }

    fun register(
        email: String,
        password: String
    ) {

        repository.register(email, password) { _, result ->
            message.value = result
        }
    }
}