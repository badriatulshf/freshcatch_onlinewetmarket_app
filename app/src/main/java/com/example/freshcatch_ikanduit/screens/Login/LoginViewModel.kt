package com.example.freshcatch_ikanduit.screens.Login


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.google.firebase.auth.FirebaseAuth

class LoginViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    // LiveData or State to store the login state
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    // Function to handle user login
    fun loginUser(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            _loginState.value = LoginState.Error("Please fill in both fields")
            return
        }

        // Start login process
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                // Firebase authentication
                auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Login successful
                        _loginState.value = LoginState.Success
                    } else {
                        // Login failed
                        _loginState.value = LoginState.Error("Invalid email or password")
                    }
                }
            } catch (e: Exception) {
                // Handle unexpected errors
                _loginState.value = LoginState.Error("An error occurred: ${e.message}")
            }
        }
    }

    // Reset the state if needed
    fun resetLoginState() {
        _loginState.value = LoginState.Idle
    }
}

