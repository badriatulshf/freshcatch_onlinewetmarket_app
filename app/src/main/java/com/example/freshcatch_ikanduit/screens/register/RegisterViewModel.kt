package com.example.freshcatch_ikanduit.screens.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState

    fun registerUser(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            _registerState.value = RegisterState.Error("Please fill in both fields")
            return
        }

        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        _registerState.value = RegisterState.Success
                    } else {
                        _registerState.value = RegisterState.Error(
                            task.exception?.message ?: "Registration failed"
                        )
                    }
                }
        }
    }

    fun resetRegisterState() {
        _registerState.value = RegisterState.Idle
    }
}
